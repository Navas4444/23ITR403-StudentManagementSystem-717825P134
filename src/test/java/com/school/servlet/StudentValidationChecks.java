package com.school.servlet;

import com.school.dao.StudentDAOImpl;
import com.school.model.Student;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.lang.reflect.Proxy;
import java.util.HashMap;
import java.util.Map;

/**
 * AI-assisted validation checks generated with ChatGPT Codex.
 * Run from the project root on JDK 17 or 21, without Tomcat or MySQL:
 * mvn test-compile org.codehaus.mojo:exec-maven-plugin:3.5.0:java -Dexec.classpathScope=test -Dexec.mainClass=com.school.servlet.StudentValidationChecks
 * Or run this class as a Java application in Eclipse.
 */
public final class StudentValidationChecks {
    private static final class Recorder extends StudentDAOImpl {
        Student saved;
        int writes;

        @Override public void save(Student student) {
            saved = student;
            writes++;
        }
    }

    private static final class Form extends BaseServlet {
        String view;

        @Override void page(HttpServletRequest req, HttpServletResponse res, String name) {
            view = name;
        }
    }

    private static int checks;

    private static void submit(boolean edit, String key, String value, boolean valid) throws Exception {
        Map<String, String> fields = new HashMap<>(Map.of(
            "name", "  Demo  ", "email", "demo@example.org", "course", "CSE",
            "semester", "4", "gpa", "8.5", "hometown", "Karur", "id", "7"));
        fields.put(key, value);
        Map<String, Object> attributes = new HashMap<>();
        ClassLoader loader = StudentValidationChecks.class.getClassLoader();
        HttpServletRequest request = (HttpServletRequest) Proxy.newProxyInstance(
            loader, new Class<?>[]{HttpServletRequest.class}, (proxy, method, args) -> {
                switch (method.getName()) {
                    case "getParameter": return fields.get(args[0]);
                    case "setCharacterEncoding": return null;
                    case "setAttribute": attributes.put((String) args[0], args[1]); return null;
                    default: throw new AssertionError(method);
                }
            });
        HttpServletResponse response = (HttpServletResponse) Proxy.newProxyInstance(
            loader, new Class<?>[]{HttpServletResponse.class}, (proxy, method, args) -> {
                if (!method.getName().equals("sendRedirect")) throw new AssertionError(method);
                attributes.put("redirect", args[0]);
                return null;
            });

        // Replace the instance DAO only on this fresh test servlet. Fail before save if unavailable.
        Form form = new Form();
        Recorder recorder = new Recorder();
        var field = BaseServlet.class.getDeclaredField("dao");
        field.setAccessible(true);
        field.set(form, recorder);
        if (form.dao != recorder) throw new AssertionError("Test DAO installation failed");

        form.save(request, response, edit);
        String context = (edit ? "update " : "add ") + key + "=" + value;
        if (valid) {
            if (recorder.writes != 1 || recorder.saved.getId() != (edit ? 7 : 0)
                    || !"Demo".equals(recorder.saved.getName())
                    || recorder.saved.getSemester() != Integer.parseInt(fields.get("semester"))
                    || recorder.saved.getGpa() != Float.parseFloat(fields.get("gpa"))
                    || !"students".equals(attributes.get("redirect")) || form.view != null)
                throw new AssertionError("Expected one validated save for " + context);
        } else if (recorder.writes != 0 || attributes.get("error") == null
                || attributes.containsKey("redirect")
                || !(edit ? "update_student" : "add_student").equals(form.view)) {
            throw new AssertionError("Expected validation error for " + context);
        }
        checks++;
    }

    public static void main(String[] args) throws Exception {
        checks = 0;
        for (boolean edit : new boolean[]{false, true}) {
            for (String s : new String[]{"1", "8"}) submit(edit, "semester", s, true);
            for (String s : new String[]{"0", "9", "x", ""}) submit(edit, "semester", s, false);
            for (String g : new String[]{"0", "10"}) submit(edit, "gpa", g, true);
            for (String g : new String[]{"-0.1", "10.1", "NaN", "Infinity", "abc"})
                submit(edit, "gpa", g, false);
            submit(edit, "email", "missing-domain@", false);
            submit(edit, "hometown", " ", false);
            submit(edit, "hometown", "a".repeat(80), true);
            submit(edit, "hometown", "a".repeat(81), false);
            submit(edit, "name", null, false);
            submit(edit, "course", "a".repeat(51), false);
        }
        submit(true, "id", "0", false);
        submit(true, "id", null, false);
        System.out.println("Passed " + checks + " student form checks.");
    }
}
