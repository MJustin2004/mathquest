package com.mathquest.test;

import com.mathquest.dao.StudentDAO;
import com.mathquest.model.Student;

public class TestStudentDAO {
    
    public static void main(String[] args) {
        System.out.println("=== Testing StudentDAO ===\n");
        
        StudentDAO studentDAO = new StudentDAO();
        
        // Test 1: Login with existing account
        System.out.println("Test 1: Login with demo account");
        Student student = studentDAO.login("student", "pass123");
        
        if (student != null) {
            System.out.println("✅ Login successful!");
            System.out.println("   Student ID: " + student.getStudentId());
            System.out.println("   Name: " + student.getFirstName() + " " + student.getLastName());
            System.out.println("   Grade: " + student.getGradeLevel());
            System.out.println("   Points: " + student.getTotalPoints());
        } else {
            System.out.println("❌ Login failed!");
        }
        
        System.out.println();
        
        // Test 2: Login with wrong credentials
        System.out.println("Test 2: Login with wrong password");
        Student wrongLogin = studentDAO.login("student", "wrongpassword");
        
        if (wrongLogin == null) {
            System.out.println("✅ Correctly rejected wrong password");
        } else {
            System.out.println("❌ Security issue - accepted wrong password!");
        }
        
        System.out.println();
        
        // Test 3: Check if username exists
        System.out.println("Test 3: Check if username exists");
        boolean exists = studentDAO.usernameExists("student");
        System.out.println("   Username 'student' exists: " + (exists ? "✅ Yes" : "❌ No"));
        
        boolean notExists = studentDAO.usernameExists("nonexistent123");
        System.out.println("   Username 'nonexistent123' exists: " + (notExists ? "❌ Yes (Wrong!)" : "✅ No (Correct!)"));
        
        System.out.println();
        
        // Test 4: Get student by ID
        System.out.println("Test 4: Get student by ID");
        Student studentById = studentDAO.getStudentById("DEMO");
        
        if (studentById != null) {
            System.out.println("✅ Found student: " + studentById.getFirstName() + " " + studentById.getLastName());
            System.out.println("   Current points: " + studentById.getTotalPoints());
        } else {
            System.out.println("❌ Student not found!");
        }
        
        System.out.println();
        System.out.println("=== All StudentDAO Tests Complete ===");
    }
}