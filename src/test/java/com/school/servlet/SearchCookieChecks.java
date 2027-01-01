package com.school.servlet;

import com.school.dao.StudentDAOImpl;
import com.school.model.Student;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.lang.reflect.Proxy;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/**
 * Run as a Java application in Eclipse, or from the project root with JDK 17/21:
 * mvn test-compile org.codehaus.mojo:exec-maven-plugin:3.5.0:java -Dexec.classpathScope=test -Dexec.mainClass=com.school.servlet.SearchCookieChecks
 * Exercises both servlet handlers without a database or a running server.
 */
public final class SearchCookieChecks {
    private static void expect(Object expected, Object actual, String label) {
        if (!Objects.equals(expected, actual))
            throw new AssertionError(label + " expected " + expected + ", got " + actual);
    }

    private static final class Exchange {
        final Map<String,Object> attributes = new HashMap<>();
        Cookie issued;
        String redirect;
        int error;

        HttpServletRequest request(String term, boolean secure, Cookie[] cookies) {
            return (HttpServletRequest) Proxy.newProxyInstance(getClass().getClassLoader(),
                new Class<?>[]{HttpServletRequest.class}, (proxy, method, args) -> switch (method.getName()) {
                    case "getParameter" -> "q".equals(args[0]) ? term : null;
                    case "getContextPath" -> "/school";
                    case "isSecure" -> secure;
                    case "getCookies" -> cookies;
                    case "setAttribute" -> attributes.put((String) args[0], args[1]);
                    default -> throw new AssertionError(method);
                });
        }

        HttpServletResponse response() {
            return (HttpServletResponse) Proxy.newProxyInstance(getClass().getClassLoader(),
                new Class<?>[]{HttpServletResponse.class}, (proxy, method, args) -> {
                    switch (method.getName()) {
                        case "addCookie" -> issued = (Cookie) args[0];
                        case "sendRedirect" -> redirect = (String) args[0];
                        case "sendError" -> error = (Integer) args[0];
                        default -> throw new AssertionError(method);
                    }
                    return null;
                });
        }
    }

    private static Cookie search(String query, boolean secure, int lifetime) throws Exception {
        Exchange x = new Exchange();
        new SearchStudentServlet().doGet(x.request(query, secure, null), x.response());
        expect(0, x.error, "unexpected HTTP error");
        expect("students", x.redirect, "redirect");
        Cookie c = x.issued;
        if (c == null) throw new AssertionError("No search cookie was issued");
        expect("lastSearch", c.getName(), "cookie name");
        expect("/school/", c.getPath(), "cookie path");
        expect(true, c.isHttpOnly(), "HTTP-only flag");
        expect(secure, c.getSecure(), "secure flag");
        expect(lifetime, c.getMaxAge(), "cookie lifetime");
        return c;
    }

    private static void visit(String expected, Cookie... cookies) throws Exception {
        Exchange x = new Exchange();
        ViewStudentServlet view = new ViewStudentServlet() {
            @Override void page(HttpServletRequest req, HttpServletResponse res, String name) {
                x.attributes.put("view", name);
            }
        };
        // Substitute a recording DAO only on this servlet instance.
        StudentDAOImpl recorder = new StudentDAOImpl() {
            @Override public List<Student> search(String term) {
                x.attributes.put("searched", term);
                return List.of();
            }
        };
        var field = BaseServlet.class.getDeclaredField("dao");
        field.setAccessible(true);
        field.set(view, recorder);
        if (view.dao != recorder) throw new AssertionError("DAO substitution failed");
        view.doGet(x.request(null, true, cookies), x.response());
        expect(expected, x.attributes.get("searched"), "DAO filter");
        expect(expected, x.attributes.get("q"), "displayed filter");
        expect("view_students", x.attributes.get("view"), "directory view");
    }

    public static void main(String[] args) throws Exception {
        visit("", (Cookie[]) null);
        Cookie unrelated = new Cookie("theme", "dark");
        visit("", unrelated);
        String term = "AI & DS + தமிழ் 100%";
        Cookie saved = search("  " + term + "  ", true, 7 * 24 * 60 * 60);
        // A later request sends only the stored name and encoded value.
        visit(term, unrelated, new Cookie(saved.getName(), saved.getValue()));
        visit("", new Cookie("lastSearch", "%ZZ"));
        Cookie cleared = search("  ", false, 0);
        expect("", cleared.getValue(), "cleared value");
        visit("", unrelated);
        String limit = "a".repeat(100);
        visit(limit, search(limit, false, 604800));
        Exchange oversized = new Exchange();
        new SearchStudentServlet().doGet(oversized.request(limit + "x", true, null), oversized.response());
        expect(400, oversized.error, "oversized query");
        expect(null, oversized.issued, "invalid query must leave the cookie unchanged");
        expect(null, oversized.redirect, "invalid query must not redirect");
        System.out.println("Search cookie regression checks passed.");
    }
}
