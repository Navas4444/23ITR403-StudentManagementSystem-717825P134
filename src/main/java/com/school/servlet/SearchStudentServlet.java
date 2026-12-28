package com.school.servlet;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.sql.SQLException;
import com.school.model.Student;
import com.school.dao.*;
import java.net.*;
import java.nio.charset.StandardCharsets;

@WebServlet("/search")
public class SearchStudentServlet extends BaseServlet {
    protected void doGet(HttpServletRequest r,HttpServletResponse out) throws ServletException,IOException {
        String term = r.getParameter("q");
        term = term==null ? "" : term.strip();
        if (term.length()>100) { out.sendError(400); return; }
        Cookie c = new Cookie("lastSearch",URLEncoder.encode(term,StandardCharsets.UTF_8));
        c.setPath(r.getContextPath()+"/");
        c.setHttpOnly(true);
        c.setSecure(r.isSecure());
        c.setMaxAge(term.isEmpty()?0:604800);
        out.addCookie(c);
        out.sendRedirect("students");
    }
}
