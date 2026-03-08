package com.mathquest.dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import com.mathquest.model.Attempt;
import com.mathquest.model.Result;
import com.mathquest.util.DatabaseConnection;

public class AttemptDAO {
    
    /**
     * Save a new attempt (returns the generated attempt ID)
     */
    public int saveAttempt(Attempt attempt) {
        String sql = "INSERT INTO Attempt (Student_Id, Lesson_Id, Score, Total_Questions, " +
                     "Correct_Answers, Time_Taken, Percentage, Status) " +
                     "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            
            stmt.setString(1, attempt.getStudentId());
            stmt.setInt(2, attempt.getLessonId());
            stmt.setInt(3, attempt.getScore());
            stmt.setInt(4, attempt.getTotalQuestions());
            stmt.setInt(5, attempt.getCorrectAnswers());
            stmt.setInt(6, attempt.getTimeTaken());
            stmt.setDouble(7, attempt.getPercentage());
            stmt.setString(8, attempt.getStatus());
            
            int rows = stmt.executeUpdate();
            
            if (rows > 0) {
                // Get the generated attempt ID
                ResultSet rs = stmt.getGeneratedKeys();
                if (rs.next()) {
                    return rs.getInt(1);
                }
            }
            
        } catch (SQLException e) {
            System.err.println("Error saving attempt: " + e.getMessage());
            e.printStackTrace();
        }
        
        return -1; // Failed
    }
    
    /**
     * Save a result for a specific question in an attempt
     */
    public boolean saveResult(Result result) {
        String sql = "INSERT INTO Result (Attempt_Id, Question_Id, Choice_Id, " +
                     "Points_Earned, Time_Spent, Is_Correct) " +
                     "VALUES (?, ?, ?, ?, ?, ?)";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, result.getAttemptId());
            stmt.setInt(2, result.getQuestionId());
            
            if (result.getChoiceId() != null) {
                stmt.setInt(3, result.getChoiceId());
            } else {
                stmt.setNull(3, Types.INTEGER);
            }
            
            stmt.setInt(4, result.getPointsEarned());
            stmt.setInt(5, result.getTimeSpent());
            stmt.setBoolean(6, result.isCorrect());
            
            int rows = stmt.executeUpdate();
            return rows > 0;
            
        } catch (SQLException e) {
            System.err.println("Error saving result: " + e.getMessage());
            e.printStackTrace();
        }
        
        return false;
    }
    
    /**
     * Get all attempts for a student
     */
    public List<Attempt> getAttemptsByStudent(String studentId) {
        List<Attempt> attempts = new ArrayList<>();
        String sql = "SELECT * FROM Attempt WHERE Student_Id = ? ORDER BY Date_Attempted DESC";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, studentId);
            ResultSet rs = stmt.executeQuery();
            
            while (rs.next()) {
                Attempt attempt = new Attempt();
                attempt.setAttemptId(rs.getInt("Attempt_Id"));
                attempt.setStudentId(rs.getString("Student_Id"));
                attempt.setLessonId(rs.getInt("Lesson_Id"));
                attempt.setScore(rs.getInt("Score"));
                attempt.setTotalQuestions(rs.getInt("Total_Questions"));
                attempt.setCorrectAnswers(rs.getInt("Correct_Answers"));
                attempt.setDateAttempted(rs.getTimestamp("Date_Attempted"));
                attempt.setTimeTaken(rs.getInt("Time_Taken"));
                attempt.setPercentage(rs.getDouble("Percentage"));
                attempt.setStatus(rs.getString("Status"));
                
                attempts.add(attempt);
            }
            
        } catch (SQLException e) {
            System.err.println("Error fetching attempts: " + e.getMessage());
            e.printStackTrace();
        }
        
        return attempts;
    }
    
    /**
     * Get best score for a student on a specific lesson
     */
    public int getBestScore(String studentId, int lessonId) {
        String sql = "SELECT MAX(Score) as BestScore FROM Attempt " +
                     "WHERE Student_Id = ? AND Lesson_Id = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, studentId);
            stmt.setInt(2, lessonId);
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                return rs.getInt("BestScore");
            }
            
        } catch (SQLException e) {
            System.err.println("Error fetching best score: " + e.getMessage());
            e.printStackTrace();
        }
        
        return 0;
    }
    
    /**
     * Get results for a specific attempt
     */
    public List<Result> getResultsByAttempt(int attemptId) {
        List<Result> results = new ArrayList<>();
        String sql = "SELECT * FROM Result WHERE Attempt_Id = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, attemptId);
            ResultSet rs = stmt.executeQuery();
            
            while (rs.next()) {
                Result result = new Result();
                result.setResultId(rs.getInt("Result_Id"));
                result.setAttemptId(rs.getInt("Attempt_Id"));
                result.setQuestionId(rs.getInt("Question_Id"));
                
                int choiceId = rs.getInt("Choice_Id");
                if (!rs.wasNull()) {
                    result.setChoiceId(choiceId);
                }
                
                result.setPointsEarned(rs.getInt("Points_Earned"));
                result.setTimeSpent(rs.getInt("Time_Spent"));
                result.setCorrect(rs.getBoolean("Is_Correct"));
                
                results.add(result);
            }
            
        } catch (SQLException e) {
            System.err.println("Error fetching results: " + e.getMessage());
            e.printStackTrace();
        }
        
        return results;
    }
}