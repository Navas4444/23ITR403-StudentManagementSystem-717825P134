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

@WebServlet("/students")
public class ViewStudentServlet extends BaseServlet {
    protected void doGet(HttpServletRequest r,HttpServletResponse out) throws ServletException,IOException {
        String term = "";
        if (r.getCookies()!=null) for (Cookie c : r.getCookies()) {
            if ("lastSearch".equals(c.getName())) {
                try { term = URLDecoder.decode(c.getValue(),StandardCharsets.UTF_8); }
                catch (IllegalArgumentException ignored) { term = ""; }
            }
        }
        try {
            r.setAttribute("q",term);
            r.setAttribute("rows",dao.search(term));
            page(r,out,"view_students");
        } catch (SQLException e) { throw new ServletException(e); }
    }
}
