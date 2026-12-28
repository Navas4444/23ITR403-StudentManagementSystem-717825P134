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

@WebServlet("/add")
public class AddStudentServlet extends BaseServlet {
    protected void doGet(HttpServletRequest r,HttpServletResponse out) throws ServletException,IOException {
        page(r,out,"add_student");
    }
    protected void doPost(HttpServletRequest r,HttpServletResponse out) throws ServletException,IOException {
        save(r,out,false);
    }
}
