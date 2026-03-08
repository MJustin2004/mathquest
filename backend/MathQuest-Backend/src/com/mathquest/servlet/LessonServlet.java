package com.mathquest.servlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.mathquest.dao.LessonDAO;
import com.mathquest.model.Lesson;
import com.mathquest.model.Question;
import com.mathquest.model.Choice;

@WebServlet("/api/lessons")
public class LessonServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    
    private LessonDAO lessonDAO = new LessonDAO();
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");
        
        // Enable CORS
        response.setHeader("Access-Control-Allow-Origin", "*");
        
        PrintWriter out = response.getWriter();
        
        try {
            String action = request.getParameter("action");
            
            if ("getAll".equals(action)) {
                // Get all lessons
                List<Lesson> lessons = lessonDAO.getAllLessons();
                
                out.print("[");
                for (int i = 0; i < lessons.size(); i++) {
                    Lesson lesson = lessons.get(i);
                    out.print(String.format(
                        "{\"id\": %d, " +
                        "\"name\": \"%s\", " +
                        "\"description\": \"%s\", " +
                        "\"minPoints\": %d, " +
                        "\"order\": %d, " +
                        "\"totalQuestions\": %d, " +
                        "\"maxPoints\": %d, " +
                        "\"emoji\": \"%s\", " +
                        "\"color\": \"%s\"}",
                        lesson.getLessonId(),
                        lesson.getLessonName(),
                        lesson.getDescription(),
                        lesson.getMinLevelRequirement(),
                        lesson.getLessonOrder(),
                        lesson.getTotalQuestions(),
                        lesson.getMaxPoints(),
                        lesson.getEmoji(),
                        lesson.getColor()
                    ));
                    
                    if (i < lessons.size() - 1) out.print(",");
                }
                out.print("]");
                
            } else if ("getQuestions".equals(action)) {
                // Get questions for a specific lesson
                int lessonId = Integer.parseInt(request.getParameter("lessonId"));
                List<Question> questions = lessonDAO.getQuestionsByLesson(lessonId);
                
                out.print("[");
                for (int i = 0; i < questions.size(); i++) {
                    Question q = questions.get(i);
                    
                    // Get choices for this question
                    List<Choice> choices = lessonDAO.getChoicesByQuestion(q.getQuestionId());
                    
                    out.print(String.format(
                        "{\"id\": %d, " +
                        "\"text\": \"%s\", " +
                        "\"points\": %d, " +
                        "\"order\": %d, " +
                        "\"choices\": [",
                        q.getQuestionId(),
                        escapeJson(q.getQuestionText()),
                        q.getPoints(),
                        q.getQuestionOrder()
                    ));
                    
                    // Add choices
                    for (int j = 0; j < choices.size(); j++) {
                        Choice c = choices.get(j);
                        out.print(String.format(
                            "{\"id\": %d, \"text\": \"%s\", \"order\": %d, \"correct\": %b}",
                            c.getChoiceId(),
                            escapeJson(c.getChoiceText()),
                            c.getChoiceOrder(),
                            c.isCorrect()
                        ));
                        if (j < choices.size() - 1) out.print(",");
                    }
                    
                    out.print("]}");
                    if (i < questions.size() - 1) out.print(",");
                }
                out.print("]");
                
            } else {
                out.print("{\"error\": \"Invalid action parameter\"}");
            }
            
        } catch (Exception e) {
            e.printStackTrace();
            out.print("{\"error\": \"" + e.getMessage() + "\"}");
        }
    }
    
    // Helper method to escape quotes in JSON strings
    private String escapeJson(String text) {
        return text.replace("\"", "\\\"").replace("\n", "\\n");
    }
}