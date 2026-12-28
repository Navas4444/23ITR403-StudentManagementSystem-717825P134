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

@WebServlet("/delete")
public class DeleteStudentServlet extends BaseServlet {
    protected void doPost(HttpServletRequest r,HttpServletResponse out) throws ServletException,IOException {
        try {
            if (dao.delete(id(r))) out.sendRedirect("students");
            else out.sendError(404);
        } catch (IllegalArgumentException e) { out.sendError(400); }
          catch (SQLException e) { throw new ServletException(e); }
    }
}
