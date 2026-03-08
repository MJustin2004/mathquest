package com.mathquest.util;

import com.sun.net.httpserver.HttpServer;
import com.sun.net.httpserver.HttpHandler;
import com.sun.net.httpserver.HttpExchange;

import com.mathquest.servlet.LoginServlet;
import com.mathquest.servlet.LessonServlet;
import com.mathquest.servlet.AttemptServlet;

import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;

public class SimpleServer {
    
    private static final int PORT = 8080;
    
    public static void main(String[] args) {
        try {
            // Create HTTP server
            HttpServer server = HttpServer.create(new InetSocketAddress(PORT), 0);
            
            System.out.println("╔════════════════════════════════════════╗");
            System.out.println("║   🧮 MathQuest CAI Server Started     ║");
            System.out.println("╚════════════════════════════════════════╝");
            System.out.println();
            System.out.println("✅ Server running at: http://localhost:" + PORT);
            System.out.println();
            System.out.println("📋 Available Endpoints:");
            System.out.println("   POST http://localhost:" + PORT + "/api/login");
            System.out.println("   GET  http://localhost:" + PORT + "/api/lessons?action=getAll");
            System.out.println("   GET  http://localhost:" + PORT + "/api/lessons?action=getQuestions&lessonId=1");
            System.out.println("   POST http://localhost:" + PORT + "/api/attempt");
            System.out.println();
            System.out.println("⚠️  Press Ctrl+C to stop the server");
            System.out.println("════════════════════════════════════════");
            System.out.println();
            
            // Create servlet wrappers
            LoginServlet loginServlet = new LoginServlet();
            LessonServlet lessonServlet = new LessonServlet();
            AttemptServlet attemptServlet = new AttemptServlet();
            
            // Register endpoints
            server.createContext("/api/login", new ServletWrapper(loginServlet));
            server.createContext("/api/lessons", new ServletWrapper(lessonServlet));
            server.createContext("/api/attempt", new ServletWrapper(attemptServlet));
            
            // Start server
            server.setExecutor(null);
            server.start();
            
        } catch (Exception e) {
            System.err.println("❌ Failed to start server!");
            e.printStackTrace();
        }
    }
    
    // Wrapper to adapt HttpServer to Servlet API
    static class ServletWrapper implements HttpHandler {
        private Object servlet;
        
        public ServletWrapper(Object servlet) {
            this.servlet = servlet;
        }
        
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            try {
                // Create simple request/response wrappers
                SimpleHttpServletRequest request = new SimpleHttpServletRequest(exchange);
                SimpleHttpServletResponse response = new SimpleHttpServletResponse(exchange);
                
                // Call the appropriate servlet method
                String method = exchange.getRequestMethod();
                
                if (servlet instanceof LoginServlet) {
                    if ("POST".equals(method)) {
                        ((LoginServlet) servlet).doPost(request, response);
                    } else {
                        ((LoginServlet) servlet).doGet(request, response);
                    }
                } else if (servlet instanceof LessonServlet) {
                    ((LessonServlet) servlet).doGet(request, response);
                } else if (servlet instanceof AttemptServlet) {
                    if ("POST".equals(method)) {
                        ((AttemptServlet) servlet).doPost(request, response);
                    }
                }
                
                // Send response
                String responseBody = response.getOutput();
                exchange.getResponseHeaders().add("Content-Type", "application/json");
                exchange.getResponseHeaders().add("Access-Control-Allow-Origin", "*");
                exchange.getResponseHeaders().add("Access-Control-Allow-Methods", "GET, POST, OPTIONS");
                exchange.getResponseHeaders().add("Access-Control-Allow-Headers", "Content-Type");
                
                exchange.sendResponseHeaders(200, responseBody.getBytes().length);
                OutputStream os = exchange.getResponseBody();
                os.write(responseBody.getBytes());
                os.close();
                
            } catch (Exception e) {
                e.printStackTrace();
                String error = "{\"error\": \"" + e.getMessage() + "\"}";
                exchange.sendResponseHeaders(500, error.getBytes().length);
                OutputStream os = exchange.getResponseBody();
                os.write(error.getBytes());
                os.close();
            }
        }
    }
}