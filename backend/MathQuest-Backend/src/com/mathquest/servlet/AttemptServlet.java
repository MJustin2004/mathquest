package com.mathquest.servlet;

import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.mathquest.dao.AttemptDAO;
import com.mathquest.dao.StudentDAO;
import com.mathquest.model.Attempt;

@WebServlet("/api/attempt")
public class AttemptServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    
    private AttemptDAO attemptDAO = new AttemptDAO();
    private StudentDAO studentDAO = new StudentDAO();
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");
        
        // Enable CORS
        response.setHeader("Access-Control-Allow-Origin", "*");
        response.setHeader("Access-Control-Allow-Methods", "POST");
        response.setHeader("Access-Control-Allow-Headers", "Content-Type");
        
        PrintWriter out = response.getWriter();
        
        try {
            // Get parameters from request
            String studentId = request.getParameter("studentId");
            int lessonId = Integer.parseInt(request.getParameter("lessonId"));
            int score = Integer.parseInt(request.getParameter("score"));
            int totalQuestions = Integer.parseInt(request.getParameter("totalQuestions"));
            int correctAnswers = Integer.parseInt(request.getParameter("correctAnswers"));
            int timeTaken = Integer.parseInt(request.getParameter("timeTaken"));
            double percentage = (double) correctAnswers / totalQuestions * 100;
            
            // Create attempt object
            Attempt attempt = new Attempt();
            attempt.setStudentId(studentId);
            attempt.setLessonId(lessonId);
            attempt.setScore(score);
            attempt.setTotalQuestions(totalQuestions);
            attempt.setCorrectAnswers(correctAnswers);
            attempt.setTimeTaken(timeTaken);
            attempt.setPercentage(percentage);
            attempt.setStatus("Completed");
            
            // Save attempt
            int attemptId = attemptDAO.saveAttempt(attempt);
            
            if (attemptId > 0) {
                // Update student points
                studentDAO.updatePoints(studentId, score);
                
                // Return success
                out.print(String.format(
                    "{\"success\": true, " +
                    "\"attemptId\": %d, " +
                    "\"message\": \"Attempt saved successfully\"}",
                    attemptId
                ));
            } else {
                out.print("{\"success\": false, \"message\": \"Failed to save attempt\"}");
            }
            
        } catch (Exception e) {
            e.printStackTrace();
            out.print("{\"success\": false, \"message\": \"" + e.getMessage() + "\"}");
        }
    }
}