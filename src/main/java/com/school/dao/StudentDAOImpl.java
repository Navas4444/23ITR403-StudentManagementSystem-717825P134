package com.school.dao;

import com.school.model.Student;
import java.sql.*;
import java.util.*;
import com.school.util.Database;

public class StudentDAOImpl implements StudentDAO {
    private Student read(ResultSet rs) throws SQLException {
        Student s = new Student();
        s.setId(rs.getInt("id"));
        s.setName(rs.getString("name"));
        s.setEmail(rs.getString("email"));
        s.setCourse(rs.getString("course"));
        s.setGpa(rs.getFloat("gpa"));
        s.setSemester(rs.getInt("semester"));
        s.setHometown(rs.getString("hometown"));
        return s;
    }

    public List<Student> search(String term) throws SQLException {
        String sql = "SELECT * FROM students WHERE LOCATE(?,name)>0 OR LOCATE(?,course)>0 ORDER BY id DESC";
        try (Connection c = Database.open(); PreparedStatement p = c.prepareStatement(sql)) {
            p.setString(1, term);
            p.setString(2, term);
            List<Student> rows = new ArrayList<>();
            try (ResultSet rs = p.executeQuery()) {
                while (rs.next()) rows.add(read(rs));
            }
            return rows;
        }
    }

    public Student find(int id) throws SQLException {
        try (Connection c = Database.open(); PreparedStatement p = c.prepareStatement("SELECT * FROM students WHERE id=?")) {
            p.setInt(1,id);
            try (ResultSet rs = p.executeQuery()) { return rs.next() ? read(rs) : null; }
        }
    }

    public void save(Student s) throws SQLException {
        boolean add = s.getId() == 0;
        String sql = add ? "INSERT INTO students(name,email,course,gpa,semester,hometown) VALUES(?,?,?,?,?,?)"
            : "UPDATE students SET name=?,email=?,course=?,gpa=?,semester=?,hometown=? WHERE id=?";
        try (Connection c = Database.open(); PreparedStatement p = c.prepareStatement(sql)) {
            p.setString(1,s.getName());
            p.setString(2,s.getEmail());
            p.setString(3,s.getCourse());
            p.setFloat(4,s.getGpa());
            p.setInt(5,s.getSemester());
            p.setString(6,s.getHometown());
            if (!add) p.setInt(7,s.getId());
            if (p.executeUpdate()==0) throw new SQLException("Missing student");
        }
    }

    public boolean delete(int id) throws SQLException {
        try (Connection c = Database.open(); PreparedStatement p = c.prepareStatement("DELETE FROM students WHERE id=?")) {
            p.setInt(1,id);
            return p.executeUpdate()==1;
        }
    }
}
