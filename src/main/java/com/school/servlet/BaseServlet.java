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
        try {
            Student s = new Student();
            if (edit) s.setId(id(r));
            s.setName(field(r,"name",100));
            s.setEmail(field(r,"email",100));
            if (!s.getEmail().matches("[^ @]+@[^ @]+[.][^ @]+")) throw new IllegalArgumentException();
            s.setCourse(field(r,"course",50));
            s.setHometown(field(r,"hometown",80));
            int semester = Integer.parseInt(field(r,"semester",2));
            float gpa = Float.parseFloat(field(r,"gpa",12));
            if (semester<1 || semester>8 || !Float.isFinite(gpa) || gpa<0 || gpa>10)
                throw new IllegalArgumentException();
            s.setSemester(semester);
            s.setGpa(gpa);
            dao.save(s);
            out.sendRedirect("students");
            return;
        } catch (IllegalArgumentException e) {
            r.setAttribute("error","Check all fields. Semester must be 1–8 and GPA must be 0–10.");
        } catch (SQLException e) {
            r.setAttribute("error",e.getErrorCode()==1062 ? "Email already registered." : "Could not save this record.");
        }
        page(r,out,edit?"update_student":"add_student");
    }
}
