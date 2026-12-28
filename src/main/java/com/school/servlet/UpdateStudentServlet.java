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

@WebServlet("/update")
public class UpdateStudentServlet extends BaseServlet {
    protected void doGet(HttpServletRequest r,HttpServletResponse out) throws ServletException,IOException {
        try {
            Student s = dao.find(id(r));
            if (s==null) { out.sendError(404); return; }
            r.setAttribute("s",s);
            page(r,out,"update_student");
        } catch (IllegalArgumentException e) { out.sendError(400); }
          catch (SQLException e) { throw new ServletException(e); }
    }
    protected void doPost(HttpServletRequest r,HttpServletResponse out) throws ServletException,IOException {
        save(r,out,true);
    }
}
