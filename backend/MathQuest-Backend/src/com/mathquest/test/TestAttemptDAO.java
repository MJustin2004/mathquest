package com.mathquest.test;

import com.mathquest.dao.AttemptDAO;
import com.mathquest.dao.StudentDAO;
import com.mathquest.model.Attempt;
import com.mathquest.model.Result;
import java.util.List;

public class TestAttemptDAO {
    
    public static void main(String[] args) {
        System.out.println("=== Testing AttemptDAO ===\n");
        
        AttemptDAO attemptDAO = new AttemptDAO();
        StudentDAO studentDAO = new StudentDAO();
        
        // Test 1: Get all attempts for DEMO student
        System.out.println("Test 1: Get attempts for DEMO student");
        List<Attempt> attempts = attemptDAO.getAttemptsByStudent("DEMO");
        
        System.out.println("Found " + attempts.size() + " attempts:");
        for (Attempt att : attempts) {
            System.out.println("   Lesson " + att.getLessonId() + 
                             " - Score: " + att.getScore() + 
                             " (" + att.getPercentage() + "%) - " +
                             att.getCorrectAnswers() + "/" + att.getTotalQuestions() + " correct");
        }
        
        System.out.println();
        
        // Test 2: Get best score for a lesson
        System.out.println("Test 2: Get best score for Lesson 1");
        int bestScore = attemptDAO.getBestScore("DEMO", 1);
        System.out.println("   Best score: " + bestScore + " points");
        
        System.out.println();
        
        // Test 3: Create a new attempt (simulation)
        System.out.println("Test 3: Save a new test attempt");
        Attempt newAttempt = new Attempt();
        newAttempt.setStudentId("DEMO");
        newAttempt.setLessonId(1);
        newAttempt.setScore(40);
        newAttempt.setTotalQuestions(5);
        newAttempt.setCorrectAnswers(4);
        newAttempt.setTimeTaken(95);
        newAttempt.setPercentage(80.0);
        newAttempt.setStatus("Completed");
        
        int attemptId = attemptDAO.saveAttempt(newAttempt);
        
        if (attemptId > 0) {
            System.out.println("✅ Attempt saved successfully! Attempt ID: " + attemptId);
            
            // Test 4: Save result for this attempt
            System.out.println("\nTest 4: Save results for this attempt");
            
            Result result1 = new Result();
            result1.setAttemptId(attemptId);
            result1.setQuestionId(1);
            result1.setChoiceId(2);
            result1.setPointsEarned(10);
            result1.setTimeSpent(18);
            result1.setCorrect(true);
            
            boolean saved = attemptDAO.saveResult(result1);
            System.out.println("   Result 1 saved: " + (saved ? "✅ Yes" : "❌ No"));
            
            // Update student points
            System.out.println("\nTest 5: Update student points");
            boolean pointsUpdated = studentDAO.updatePoints("DEMO", 40);
            if (pointsUpdated) {
                System.out.println("✅ Points updated! Student now has more points.");
            } else {
                System.out.println("❌ Failed to update points");
            }
            
            // Verify results were saved
            System.out.println("\nTest 6: Retrieve saved results");
            List<Result> results = attemptDAO.getResultsByAttempt(attemptId);
            System.out.println("   Found " + results.size() + " result(s) for this attempt");
            
        } else {
            System.out.println("❌ Failed to save attempt!");
        }
        
        System.out.println();
        System.out.println("=== All AttemptDAO Tests Complete ===");
    }
}