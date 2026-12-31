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

abstract class BaseServlet extends HttpServlet {
    final StudentDAO dao = new StudentDAOImpl();

    String field(HttpServletRequest r,String key,int max) {
        String v = r.getParameter(key);
        if (v==null || v.isBlank() || v.strip().length()>max) throw new IllegalArgumentException();
        return v.strip();
    }

    int id(HttpServletRequest r) {
        int value = Integer.parseInt(field(r,"id",10));
        if (value<1) throw new IllegalArgumentException();
        return value;
    }

    void page(HttpServletRequest r,HttpServletResponse out,String view) throws ServletException,IOException {
        r.getRequestDispatcher("/WEB-INF/"+view+".jsp").forward(r,out);
    }

    void save(HttpServletRequest r,HttpServletResponse out,boolean edit) throws ServletException,IOException {
        r.setCharacterEncoding("UTF-8");
        String current = "id";
        try {
            Student s = new Student();
            if (edit) s.setId(id(r));
            current = "name";
            s.setName(field(r,"name",100));
            current = "email";
            s.setEmail(field(r,"email",100));
            if (!s.getEmail().matches("[^ @]+@[^ @]+[.][^ @]+")) throw new IllegalArgumentException();
            current = "course";
            s.setCourse(field(r,"course",50));
            current = "hometown";
            s.setHometown(field(r,"hometown",80));
            current = "semester";
            int semester = Integer.parseInt(field(r,"semester",2));
            if (semester < 1 || semester > 8) throw new IllegalArgumentException();
            current = "gpa";
            float gpa = Float.parseFloat(field(r,"gpa",12));
            if (!Float.isFinite(gpa) || gpa<0 || gpa>10)
                throw new IllegalArgumentException();
            s.setSemester(semester);
            s.setGpa(gpa);
            dao.save(s);
            out.sendRedirect("students");
            return;
        } catch (IllegalArgumentException e) {
            if (!current.equals("id")) r.setAttribute("invalidField", current);
            r.setAttribute("error", switch (current) {
                case "name" -> "Enter a student name of up to 100 characters.";
                case "email" -> "Enter a valid email address of up to 100 characters.";
                case "course" -> "Enter a course of up to 50 characters.";
                case "hometown" -> "Enter a hometown of up to 80 characters.";
                case "semester" -> "Enter a whole semester number from 1 to 8.";
                case "gpa" -> "Enter a GPA from 0 to 10.";
                default -> "The student ID is invalid. Reopen the record from the directory.";
            });
        } catch (SQLException e) {
            if (e.getErrorCode() == 1062) r.setAttribute("invalidField", "email");
            r.setAttribute("error",e.getErrorCode()==1062 ? "Email already registered. Enter a different address." : "Could not save this record.");
        }
        page(r,out,edit?"update_student":"add_student");
    }
}
