package com.mathquest.dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import com.mathquest.model.Lesson;
import com.mathquest.model.Question;
import com.mathquest.model.Choice;
import com.mathquest.util.DatabaseConnection;

public class LessonDAO {
    
    /**
     * Get all lessons ordered by lesson order
     */
    public List<Lesson> getAllLessons() {
        List<Lesson> lessons = new ArrayList<>();
        String sql = "SELECT * FROM Lesson ORDER BY Lesson_Order";
        
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                Lesson lesson = new Lesson();
                lesson.setLessonId(rs.getInt("Lesson_Id"));
                lesson.setLessonName(rs.getString("Lesson_Name"));
                lesson.setDescription(rs.getString("Description"));
                lesson.setMinLevelRequirement(rs.getInt("MinLevelRequirement"));
                lesson.setLessonOrder(rs.getInt("Lesson_Order"));
                lesson.setTotalQuestions(rs.getInt("Total_Questions"));
                lesson.setMaxPoints(rs.getInt("Max_Points"));
                lesson.setEmoji(rs.getString("Emoji"));
                lesson.setColor(rs.getString("Color"));
                lesson.setCreatedDate(rs.getTimestamp("Created_Date"));
                
                lessons.add(lesson);
            }
            
        } catch (SQLException e) {
            System.err.println("Error fetching lessons: " + e.getMessage());
            e.printStackTrace();
        }
        
        return lessons;
    }
    
    /**
     * Get a specific lesson by ID
     */
    public Lesson getLessonById(int lessonId) {
        String sql = "SELECT * FROM Lesson WHERE Lesson_Id = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, lessonId);
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                Lesson lesson = new Lesson();
                lesson.setLessonId(rs.getInt("Lesson_Id"));
                lesson.setLessonName(rs.getString("Lesson_Name"));
                lesson.setDescription(rs.getString("Description"));
                lesson.setMinLevelRequirement(rs.getInt("MinLevelRequirement"));
                lesson.setLessonOrder(rs.getInt("Lesson_Order"));
                lesson.setTotalQuestions(rs.getInt("Total_Questions"));
                lesson.setMaxPoints(rs.getInt("Max_Points"));
                lesson.setEmoji(rs.getString("Emoji"));
                lesson.setColor(rs.getString("Color"));
                lesson.setCreatedDate(rs.getTimestamp("Created_Date"));
                
                return lesson;
            }
            
        } catch (SQLException e) {
            System.err.println("Error fetching lesson: " + e.getMessage());
            e.printStackTrace();
        }
        
        return null;
    }
    
    /**
     * Get all questions for a specific lesson
     */
    public List<Question> getQuestionsByLesson(int lessonId) {
        List<Question> questions = new ArrayList<>();
        String sql = "SELECT * FROM Question WHERE Lesson_Id = ? ORDER BY Question_Order";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, lessonId);
            ResultSet rs = stmt.executeQuery();
            
            while (rs.next()) {
                Question question = new Question();
                question.setQuestionId(rs.getInt("Question_Id"));
                question.setLessonId(rs.getInt("Lesson_Id"));
                question.setQuestionText(rs.getString("Question_Text"));
                question.setPoints(rs.getInt("Points"));
                question.setDifficultyLevel(rs.getString("Difficulty_Level"));
                question.setQuestionOrder(rs.getInt("Question_Order"));
                question.setCreatedDate(rs.getTimestamp("Created_Date"));
                
                questions.add(question);
            }
            
        } catch (SQLException e) {
            System.err.println("Error fetching questions: " + e.getMessage());
            e.printStackTrace();
        }
        
        return questions;
    }
    
    /**
     * Get all choices for a specific question
     */
    public List<Choice> getChoicesByQuestion(int questionId) {
        List<Choice> choices = new ArrayList<>();
        String sql = "SELECT * FROM Choice WHERE Question_Id = ? ORDER BY Choice_Order";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, questionId);
            ResultSet rs = stmt.executeQuery();
            
            while (rs.next()) {
                Choice choice = new Choice();
                choice.setChoiceId(rs.getInt("Choice_Id"));
                choice.setQuestionId(rs.getInt("Question_Id"));
                choice.setChoiceText(rs.getString("Choice_Text"));
                choice.setChoiceOrder(rs.getInt("Choice_Order"));
                choice.setCorrect(rs.getBoolean("Is_Correct"));
                
                choices.add(choice);
            }
            
        } catch (SQLException e) {
            System.err.println("Error fetching choices: " + e.getMessage());
            e.printStackTrace();
        }
        
        return choices;
    }
    
    /**
     * Get the correct choice for a question
     */
    public Choice getCorrectChoice(int questionId) {
        String sql = "SELECT * FROM Choice WHERE Question_Id = ? AND Is_Correct = TRUE";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, questionId);
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                Choice choice = new Choice();
                choice.setChoiceId(rs.getInt("Choice_Id"));
                choice.setQuestionId(rs.getInt("Question_Id"));
                choice.setChoiceText(rs.getString("Choice_Text"));
                choice.setChoiceOrder(rs.getInt("Choice_Order"));
                choice.setCorrect(true);
                
                return choice;
            }
            
        } catch (SQLException e) {
            System.err.println("Error fetching correct choice: " + e.getMessage());
            e.printStackTrace();
        }
        
        return null;
    }
}