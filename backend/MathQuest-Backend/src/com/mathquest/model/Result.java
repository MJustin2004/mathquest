package com.mathquest.model;

public class Result {
    
    // Fields matching the Result table columns
    private int resultId;
    private int attemptId;
    private int questionId;
    private Integer choiceId; // Integer (not int) because it can be null
    private int pointsEarned;
    private int timeSpent;
    private boolean isCorrect;
    
    // Constructor - Empty
    public Result() {
    }
    
    // Constructor - Full
    public Result(int resultId, int attemptId, int questionId, Integer choiceId,
                  int pointsEarned, int timeSpent, boolean isCorrect) {
        this.resultId = resultId;
        this.attemptId = attemptId;
        this.questionId = questionId;
        this.choiceId = choiceId;
        this.pointsEarned = pointsEarned;
        this.timeSpent = timeSpent;
        this.isCorrect = isCorrect;
    }
    
    // Getters and Setters
    public int getResultId() {
        return resultId;
    }
    
    public void setResultId(int resultId) {
        this.resultId = resultId;
    }
    
    public int getAttemptId() {
        return attemptId;
    }
    
    public void setAttemptId(int attemptId) {
        this.attemptId = attemptId;
    }
    
    public int getQuestionId() {
        return questionId;
    }
    
    public void setQuestionId(int questionId) {
        this.questionId = questionId;
    }
    
    public Integer getChoiceId() {
        return choiceId;
    }
    
    public void setChoiceId(Integer choiceId) {
        this.choiceId = choiceId;
    }
    
    public int getPointsEarned() {
        return pointsEarned;
    }
    
    public void setPointsEarned(int pointsEarned) {
        this.pointsEarned = pointsEarned;
    }
    
    public int getTimeSpent() {
        return timeSpent;
    }
    
    public void setTimeSpent(int timeSpent) {
        this.timeSpent = timeSpent;
    }
    
    public boolean isCorrect() {
        return isCorrect;
    }
    
    public void setCorrect(boolean correct) {
        isCorrect = correct;
    }
    
    @Override
    public String toString() {
        return "Result{" +
                "id=" + resultId +
                ", attemptId=" + attemptId +
                ", questionId=" + questionId +
                ", correct=" + isCorrect +
                ", points=" + pointsEarned +
                '}';
    }
}