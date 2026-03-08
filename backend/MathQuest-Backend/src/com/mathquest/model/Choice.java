package com.mathquest.model;

public class Choice {
    
    // Fields matching the Choice table columns
    private int choiceId;
    private int questionId;
    private String choiceText;
    private int choiceOrder;
    private boolean isCorrect;
    
    // Constructor - Empty
    public Choice() {
    }
    
    // Constructor - Full
    public Choice(int choiceId, int questionId, String choiceText, 
                  int choiceOrder, boolean isCorrect) {
        this.choiceId = choiceId;
        this.questionId = questionId;
        this.choiceText = choiceText;
        this.choiceOrder = choiceOrder;
        this.isCorrect = isCorrect;
    }
    
    // Getters and Setters
    public int getChoiceId() {
        return choiceId;
    }
    
    public void setChoiceId(int choiceId) {
        this.choiceId = choiceId;
    }
    
    public int getQuestionId() {
        return questionId;
    }
    
    public void setQuestionId(int questionId) {
        this.questionId = questionId;
    }
    
    public String getChoiceText() {
        return choiceText;
    }
    
    public void setChoiceText(String choiceText) {
        this.choiceText = choiceText;
    }
    
    public int getChoiceOrder() {
        return choiceOrder;
    }
    
    public void setChoiceOrder(int choiceOrder) {
        this.choiceOrder = choiceOrder;
    }
    
    public boolean isCorrect() {
        return isCorrect;
    }
    
    public void setCorrect(boolean correct) {
        isCorrect = correct;
    }
    
    @Override
    public String toString() {
        return "Choice{" +
                "id=" + choiceId +
                ", questionId=" + questionId +
                ", text='" + choiceText + '\'' +
                ", correct=" + isCorrect +
                '}';
    }
}