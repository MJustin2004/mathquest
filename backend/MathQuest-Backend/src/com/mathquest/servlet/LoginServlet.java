package com.mathquest.servlet;

import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.mathquest.dao.StudentDAO;
import com.mathquest.model.Student;

@WebServlet("/api/login")
public class LoginServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    
    private StudentDAO studentDAO = new StudentDAO();
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        // Set response type to JSON
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");
        
        // Enable CORS (allows frontend to call this from different port)
        response.setHeader("Access-Control-Allow-Origin", "*");
        response.setHeader("Access-Control-Allow-Methods", "POST, GET, OPTIONS");
        response.setHeader("Access-Control-Allow-Headers", "Content-Type");
        
        PrintWriter out = response.getWriter();
        
        try {
            // Get username and password from request
            String username = request.getParameter("username");
            String password = request.getParameter("password");
            
            // Validate input
            if (username == null || password == null || username.isEmpty() || password.isEmpty()) {
                out.print("{\"success\": false, \"message\": \"Username and password required\"}");
                return;
            }
            
            // Try to login
            Student student = studentDAO.login(username, password);
            
            if (student != null) {
                // Login successful - create session
                HttpSession session = request.getSession();
                session.setAttribute("student", student);
                session.setAttribute("studentId", student.getStudentId());
                
                // Return success JSON with student data
                out.print(String.format(
                    "{\"success\": true, " +
                    "\"student\": {" +
                        "\"id\": \"%s\", " +
                        "\"firstName\": \"%s\", " +
                        "\"lastName\": \"%s\", " +
                        "\"grade\": %d, " +
                        "\"email\": \"%s\", " +
                        "\"username\": \"%s\", " +
                        "\"points\": %d" +
                    "}}",
                    student.getStudentId(),
                    student.getFirstName(),
                    student.getLastName(),
                    student.getGradeLevel(),
                    student.getEmail(),
                    student.getUsername(),
                    student.getTotalPoints()
                ));
                
            } else {
                // Login failed
                out.print("{\"success\": false, \"message\": \"Invalid username or password\"}");
            }
            
        } catch (Exception e) {
            e.printStackTrace();
            out.print("{\"success\": false, \"message\": \"Server error: " + e.getMessage() + "\"}");
        }
    }
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        response.setContentType("application/json");
        PrintWriter out = response.getWriter();
        out.print("{\"message\": \"Please use POST method for login\"}");
    }
}