package com.mathquest.model;

import java.util.Date;

public class Attempt {
    
    // Fields matching the Attempt table columns
    private int attemptId;
    private String studentId;
    private int lessonId;
    private int score;
    private int totalQuestions;
    private int correctAnswers;
    private Date dateAttempted;
    private int timeTaken;
    private double percentage;
    private String status;
    
    // Constructor - Empty
    public Attempt() {
    }
    
    // Constructor - Full
    public Attempt(int attemptId, String studentId, int lessonId, int score, 
                   int totalQuestions, int correctAnswers, int timeTaken, 
                   double percentage, String status) {
        this.attemptId = attemptId;
        this.studentId = studentId;
        this.lessonId = lessonId;
        this.score = score;
        this.totalQuestions = totalQuestions;
        this.correctAnswers = correctAnswers;
        this.timeTaken = timeTaken;
        this.percentage = percentage;
        this.status = status;
    }
    
    // Getters and Setters
    public int getAttemptId() {
        return attemptId;
    }
    
    public void setAttemptId(int attemptId) {
        this.attemptId = attemptId;
    }
    
    public String getStudentId() {
        return studentId;
    }
    
    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }
    
    public int getLessonId() {
        return lessonId;
    }
    
    public void setLessonId(int lessonId) {
        this.lessonId = lessonId;
    }
    
    public int getScore() {
        return score;
    }
    
    public void setScore(int score) {
        this.score = score;
    }
    
    public int getTotalQuestions() {
        return totalQuestions;
    }
    
    public void setTotalQuestions(int totalQuestions) {
        this.totalQuestions = totalQuestions;
    }
    
    public int getCorrectAnswers() {
        return correctAnswers;
    }
    
    public void setCorrectAnswers(int correctAnswers) {
        this.correctAnswers = correctAnswers;
    }
    
    public Date getDateAttempted() {
        return dateAttempted;
    }
    
    public void setDateAttempted(Date dateAttempted) {
        this.dateAttempted = dateAttempted;
    }
    
    public int getTimeTaken() {
        return timeTaken;
    }
    
    public void setTimeTaken(int timeTaken) {
        this.timeTaken = timeTaken;
    }
    
    public double getPercentage() {
        return percentage;
    }
    
    public void setPercentage(double percentage) {
        this.percentage = percentage;
    }
    
    public String getStatus() {
        return status;
    }
    
    public void setStatus(String status) {
        this.status = status;
    }
    
    @Override
    public String toString() {
        return "Attempt{" +
                "id=" + attemptId +
                ", studentId='" + studentId + '\'' +
                ", lessonId=" + lessonId +
                ", score=" + score +
                ", percentage=" + percentage + "%" +
                '}';
    }
}