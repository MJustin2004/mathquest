package com.mathquest.dao;

import java.sql.*;
import com.mathquest.model.Student;
import com.mathquest.util.DatabaseConnection;

public class StudentDAO {
    
    /**
     * Login - Check if username and password match
     */
    public Student login(String username, String password) {
        String sql = "SELECT * FROM Student WHERE Username = ? AND Password = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, username);
            stmt.setString(2, password);
            
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                // Create Student object from database result
                Student student = new Student();
                student.setStudentId(rs.getString("Student_Id"));
                student.setFirstName(rs.getString("Student_FirstName"));
                student.setLastName(rs.getString("Student_LastName"));
                student.setGradeLevel(rs.getInt("GradeLevel"));
                student.setEmail(rs.getString("Student_Email"));
                student.setUsername(rs.getString("Username"));
                student.setPassword(rs.getString("Password"));
                student.setTotalPoints(rs.getInt("Total_Points"));
                student.setDateRegistered(rs.getTimestamp("Date_Registered"));
                student.setLastLogin(rs.getTimestamp("Last_Login"));
                
                // Update last login time
                updateLastLogin(student.getStudentId());
                
                return student;
            }
            
        } catch (SQLException e) {
            System.err.println("Login failed: " + e.getMessage());
            e.printStackTrace();
        }
        
        return null; // Login failed
    }
    
    /**
     * Register a new student
     */
    public boolean register(Student student) {
        String sql = "INSERT INTO Student (Student_Id, Student_FirstName, Student_LastName, " +
                     "GradeLevel, Student_Email, Username, Password, Total_Points) " +
                     "VALUES (?, ?, ?, ?, ?, ?, ?, 0)";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, student.getStudentId());
            stmt.setString(2, student.getFirstName());
            stmt.setString(3, student.getLastName());
            stmt.setInt(4, student.getGradeLevel());
            stmt.setString(5, student.getEmail());
            stmt.setString(6, student.getUsername());
            stmt.setString(7, student.getPassword());
            
            int rows = stmt.executeUpdate();
            return rows > 0;
            
        } catch (SQLException e) {
            System.err.println("Registration failed: " + e.getMessage());
            e.printStackTrace();
        }
        
        return false;
    }
    
    /**
     * Get student by ID
     */
    public Student getStudentById(String studentId) {
        String sql = "SELECT * FROM Student WHERE Student_Id = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, studentId);
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                Student student = new Student();
                student.setStudentId(rs.getString("Student_Id"));
                student.setFirstName(rs.getString("Student_FirstName"));
                student.setLastName(rs.getString("Student_LastName"));
                student.setGradeLevel(rs.getInt("GradeLevel"));
                student.setEmail(rs.getString("Student_Email"));
                student.setUsername(rs.getString("Username"));
                student.setPassword(rs.getString("Password"));
                student.setTotalPoints(rs.getInt("Total_Points"));
                student.setDateRegistered(rs.getTimestamp("Date_Registered"));
                student.setLastLogin(rs.getTimestamp("Last_Login"));
                return student;
            }
            
        } catch (SQLException e) {
            System.err.println("Error fetching student: " + e.getMessage());
            e.printStackTrace();
        }
        
        return null;
    }
    
    /**
     * Update student's total points
     */
    public boolean updatePoints(String studentId, int pointsToAdd) {
        String sql = "UPDATE Student SET Total_Points = Total_Points + ? WHERE Student_Id = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, pointsToAdd);
            stmt.setString(2, studentId);
            
            int rows = stmt.executeUpdate();
            return rows > 0;
            
        } catch (SQLException e) {
            System.err.println("Error updating points: " + e.getMessage());
            e.printStackTrace();
        }
        
        return false;
    }
    
    /**
     * Update last login time
     */
    private void updateLastLogin(String studentId) {
        String sql = "UPDATE Student SET Last_Login = NOW() WHERE Student_Id = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, studentId);
            stmt.executeUpdate();
            
        } catch (SQLException e) {
            // Silent fail - not critical
        }
    }
    
    /**
     * Check if username already exists
     */
    public boolean usernameExists(String username) {
        String sql = "SELECT COUNT(*) FROM Student WHERE Username = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, username);
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                return rs.getInt(1) > 0;
            }
            
        } catch (SQLException e) {
            System.err.println("Error checking username: " + e.getMessage());
        }
        
        return false;
    }
}