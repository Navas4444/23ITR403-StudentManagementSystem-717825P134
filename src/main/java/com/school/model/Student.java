package com.school.model;

public class Student {
     private int id;
     private String name;
     private String email;
     private String course;
     private float gpa;
     private int semester;
     private String hometown;

    public int getId() { return id; }
    public void setId(int value) { id = value; }
    public String getName() { return name; }
    public void setName(String value) { name = value; }
    public String getEmail() { return email; }
    public void setEmail(String value) { email = value; }
    public String getCourse() { return course; }
    public void setCourse(String value) { course = value; }
    public float getGpa() { return gpa; }
    public void setGpa(float value) { gpa = value; }
    public int getSemester() { return semester; }
    public void setSemester(int value) { semester = value; }
    public String getHometown() { return hometown; }
    public void setHometown(String value) { hometown = value; }
}
