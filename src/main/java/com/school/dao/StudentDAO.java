package com.school.dao;

import com.school.model.Student;
import java.sql.*;
import java.util.*;

public interface StudentDAO {
    List<Student> search(String term) throws SQLException;
    Student find(int id) throws SQLException;
    void save(Student student) throws SQLException;
    boolean delete(int id) throws SQLException;
}
