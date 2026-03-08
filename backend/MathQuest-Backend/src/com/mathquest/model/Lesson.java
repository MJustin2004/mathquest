package com.mathquest.model;

import java.util.Date;

public class Lesson {
    
    // Fields matching the Lesson table columns
    private int lessonId;
    private String lessonName;
    private String description;
    private int minLevelRequirement;
    private int lessonOrder;
    private int totalQuestions;
    private int maxPoints;
    private String emoji;
    private String color;
    private Date createdDate;
    
    // Constructor - Empty
    public Lesson() {
    }
    
    // Constructor - Full
    public Lesson(int lessonId, String lessonName, String description, int minLevelRequirement,
                  int lessonOrder, int totalQuestions, int maxPoints, String emoji, String color) {
        this.lessonId = lessonId;
        this.lessonName = lessonName;
        this.description = description;
        this.minLevelRequirement = minLevelRequirement;
        this.lessonOrder = lessonOrder;
        this.totalQuestions = totalQuestions;
        this.maxPoints = maxPoints;
        this.emoji = emoji;
        this.color = color;
    }
    
    // Getters and Setters
    public int getLessonId() {
        return lessonId;
    }
    
    public void setLessonId(int lessonId) {
        this.lessonId = lessonId;
    }
    
    public String getLessonName() {
        return lessonName;
    }
    
    public void setLessonName(String lessonName) {
        this.lessonName = lessonName;
    }
    
    public String getDescription() {
        return description;
    }
    
    public void setDescription(String description) {
        this.description = description;
    }
    
    public int getMinLevelRequirement() {
        return minLevelRequirement;
    }
    
    public void setMinLevelRequirement(int minLevelRequirement) {
        this.minLevelRequirement = minLevelRequirement;
    }
    
    public int getLessonOrder() {
        return lessonOrder;
    }
    
    public void setLessonOrder(int lessonOrder) {
        this.lessonOrder = lessonOrder;
    }
    
    public int getTotalQuestions() {
        return totalQuestions;
    }
    
    public void setTotalQuestions(int totalQuestions) {
        this.totalQuestions = totalQuestions;
    }
    
    public int getMaxPoints() {
        return maxPoints;
    }
    
    public void setMaxPoints(int maxPoints) {
        this.maxPoints = maxPoints;
    }
    
    public String getEmoji() {
        return emoji;
    }
    
    public void setEmoji(String emoji) {
        this.emoji = emoji;
    }
    
    public String getColor() {
        return color;
    }
    
    public void setColor(String color) {
        this.color = color;
    }
    
    public Date getCreatedDate() {
        return createdDate;
    }
    
    public void setCreatedDate(Date createdDate) {
        this.createdDate = createdDate;
    }
    
    @Override
    public String toString() {
        return "Lesson{" +
                "id=" + lessonId +
                ", name='" + lessonName + '\'' +
                ", minPoints=" + minLevelRequirement +
                ", questions=" + totalQuestions +
                '}';
    }
}