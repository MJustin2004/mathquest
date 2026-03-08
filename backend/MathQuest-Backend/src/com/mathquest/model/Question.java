package com.mathquest.model;

import java.util.Date;

public class Question {
    
    // Fields matching the Question table columns
    private int questionId;
    private int lessonId;
    private String questionText;
    private int points;
    private String difficultyLevel;
    private int questionOrder;
    private Date createdDate;
    
    // Constructor - Empty
    public Question() {
    }
    
    // Constructor - Full
    public Question(int questionId, int lessonId, String questionText, 
                    int points, String difficultyLevel, int questionOrder) {
        this.questionId = questionId;
        this.lessonId = lessonId;
        this.questionText = questionText;
        this.points = points;
        this.difficultyLevel = difficultyLevel;
        this.questionOrder = questionOrder;
    }
    
    // Getters and Setters
    public int getQuestionId() {
        return questionId;
    }
    
    public void setQuestionId(int questionId) {
        this.questionId = questionId;
    }
    
    public int getLessonId() {
        return lessonId;
    }
    
    public void setLessonId(int lessonId) {
        this.lessonId = lessonId;
    }
    
    public String getQuestionText() {
        return questionText;
    }
    
    public void setQuestionText(String questionText) {
        this.questionText = questionText;
    }
    
    public int getPoints() {
        return points;
    }
    
    public void setPoints(int points) {
        this.points = points;
    }
    
    public String getDifficultyLevel() {
        return difficultyLevel;
    }
    
    public void setDifficultyLevel(String difficultyLevel) {
        this.difficultyLevel = difficultyLevel;
    }
    
    public int getQuestionOrder() {
        return questionOrder;
    }
    
    public void setQuestionOrder(int questionOrder) {
        this.questionOrder = questionOrder;
    }
    
    public Date getCreatedDate() {
        return createdDate;
    }
    
    public void setCreatedDate(Date createdDate) {
        this.createdDate = createdDate;
    }
    
    @Override
    public String toString() {
        return "Question{" +
                "id=" + questionId +
                ", lessonId=" + lessonId +
                ", text='" + questionText + '\'' +
                ", points=" + points +
                '}';
    }
}