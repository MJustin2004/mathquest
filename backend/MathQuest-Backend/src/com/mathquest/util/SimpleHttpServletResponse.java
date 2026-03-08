package com.mathquest.util;

import com.sun.net.httpserver.HttpExchange;
import javax.servlet.http.*;
import java.io.*;

public class SimpleHttpServletResponse extends HttpServletResponseWrapper {
    
    private StringWriter output;
    private PrintWriter writer;
    
    public SimpleHttpServletResponse(HttpExchange exchange) {
        super(null);
        this.output = new StringWriter();
        this.writer = new PrintWriter(output);
    }
    
    @Override
    public PrintWriter getWriter() throws IOException {
        return writer;
    }
    
    @Override
    public void setContentType(String type) {
        // Handled by SimpleServer
    }
    
    @Override
    public void setCharacterEncoding(String charset) {
        // Handled by SimpleServer
    }
    
    @Override
    public void setHeader(String name, String value) {
        // Handled by SimpleServer
    }
    
    public String getOutput() {
        writer.flush();
        return output.toString();
    }
}