package com.mathquest.test;

import com.mathquest.dao.LessonDAO;
import com.mathquest.model.Lesson;
import com.mathquest.model.Question;
import com.mathquest.model.Choice;
import java.util.List;

public class TestLessonDAO {
    
    public static void main(String[] args) {
        System.out.println("=== Testing LessonDAO ===\n");
        
        LessonDAO lessonDAO = new LessonDAO();
        
        // Test 1: Get all lessons
        System.out.println("Test 1: Get all lessons");
        List<Lesson> lessons = lessonDAO.getAllLessons();
        
        System.out.println("Found " + lessons.size() + " lessons:");
        for (Lesson lesson : lessons) {
            System.out.println("   " + lesson.getEmoji() + " " + lesson.getLessonName() + 
                             " (Min points: " + lesson.getMinLevelRequirement() + 
                             ", Questions: " + lesson.getTotalQuestions() + ")");
        }
        
        System.out.println();
        
        // Test 2: Get a specific lesson
        System.out.println("Test 2: Get lesson by ID (Lesson 1)");
        Lesson lesson = lessonDAO.getLessonById(1);
        
        if (lesson != null) {
            System.out.println("✅ Found lesson:");
            System.out.println("   Name: " + lesson.getLessonName());
            System.out.println("   Description: " + lesson.getDescription());
            System.out.println("   Max Points: " + lesson.getMaxPoints());
        } else {
            System.out.println("❌ Lesson not found!");
        }
        
        System.out.println();
        
        // Test 3: Get questions for lesson 1
        System.out.println("Test 3: Get questions for Lesson 1");
        List<Question> questions = lessonDAO.getQuestionsByLesson(1);
        
        System.out.println("Found " + questions.size() + " questions:");
        for (Question q : questions) {
            System.out.println("   Q" + q.getQuestionOrder() + ": " + q.getQuestionText() + 
                             " (" + q.getPoints() + " points)");
        }
        
        System.out.println();
        
        // Test 4: Get choices for the first question
        if (!questions.isEmpty()) {
            int firstQuestionId = questions.get(0).getQuestionId();
            System.out.println("Test 4: Get choices for Question " + firstQuestionId);
            List<Choice> choices = lessonDAO.getChoicesByQuestion(firstQuestionId);
            
            System.out.println("Found " + choices.size() + " choices:");
            char letter = 'A';
            for (Choice choice : choices) {
                String correct = choice.isCorrect() ? " ✅ CORRECT" : "";
                System.out.println("   " + letter + ") " + choice.getChoiceText() + correct);
                letter++;
            }
            
            System.out.println();
            
            // Test 5: Get correct choice
            System.out.println("Test 5: Get correct choice for Question " + firstQuestionId);
            Choice correctChoice = lessonDAO.getCorrectChoice(firstQuestionId);
            if (correctChoice != null) {
                System.out.println("✅ Correct answer: " + correctChoice.getChoiceText());
            } else {
                System.out.println("❌ Could not find correct answer!");
            }
        }
        
        System.out.println();
        System.out.println("=== All LessonDAO Tests Complete ===");
    }
}