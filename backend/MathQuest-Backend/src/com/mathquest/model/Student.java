package com.mathquest.model;

import java.util.Date;

public class Student {
    
    // Fields matching the Student table columns
    private String studentId;
    private String firstName;
    private String lastName;
    private int gradeLevel;
    private String email;
    private String username;
    private String password;
    private int totalPoints;
    private Date dateRegistered;
    private Date lastLogin;
    
    // Constructor - Empty (for creating new objects)
    public Student() {
    }
    
    // Constructor - Full (for loading from database)
    public Student(String studentId, String firstName, String lastName, int gradeLevel, 
                   String email, String username, String password, int totalPoints) {
        this.studentId = studentId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.gradeLevel = gradeLevel;
        this.email = email;
        this.username = username;
        this.password = password;
        this.totalPoints = totalPoints;
    }
    
    // Getters and Setters
    public String getStudentId() {
        return studentId;
    }
    
    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }
    
    public String getFirstName() {
        return firstName;
    }
    
    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }
    
    public String getLastName() {
        return lastName;
    }
    
    public void setLastName(String lastName) {
        this.lastName = lastName;
    }
    
    public int getGradeLevel() {
        return gradeLevel;
    }
    
    public void setGradeLevel(int gradeLevel) {
        this.gradeLevel = gradeLevel;
    }
    
    public String getEmail() {
        return email;
    }
    
    public void setEmail(String email) {
        this.email = email;
    }
    
    public String getUsername() {
        return username;
    }
    
    public void setUsername(String username) {
        this.username = username;
    }
    
    public String getPassword() {
        return password;
    }
    
    public void setPassword(String password) {
        this.password = password;
    }
    
    public int getTotalPoints() {
        return totalPoints;
    }
    
    public void setTotalPoints(int totalPoints) {
        this.totalPoints = totalPoints;
    }
    
    public Date getDateRegistered() {
        return dateRegistered;
    }
    
    public void setDateRegistered(Date dateRegistered) {
        this.dateRegistered = dateRegistered;
    }
    
    public Date getLastLogin() {
        return lastLogin;
    }
    
    public void setLastLogin(Date lastLogin) {
        this.lastLogin = lastLogin;
    }
    
    // toString method for easy printing
    @Override
    public String toString() {
        return "Student{" +
                "studentId='" + studentId + '\'' +
                ", name='" + firstName + " " + lastName + '\'' +
                ", grade=" + gradeLevel +
                ", points=" + totalPoints +
                '}';
    }
}