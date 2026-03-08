package com.mathquest.util;

import com.sun.net.httpserver.HttpExchange;
import javax.servlet.http.*;
import java.io.*;
import java.net.URLDecoder;
import java.util.*;

public class SimpleHttpServletRequest extends HttpServletRequestWrapper {
    
    private HttpExchange exchange;
    private Map<String, String> parameters;
    
    public SimpleHttpServletRequest(HttpExchange exchange) {
        super(null);
        this.exchange = exchange;
        this.parameters = new HashMap<>();
        parseParameters();
    }
    
    private void parseParameters() {
        // Parse query string
        String query = exchange.getRequestURI().getQuery();
        if (query != null) {
            String[] pairs = query.split("&");
            for (String pair : pairs) {
                int idx = pair.indexOf("=");
                try {
                    String key = idx > 0 ? URLDecoder.decode(pair.substring(0, idx), "UTF-8") : pair;
                    String value = idx > 0 && pair.length() > idx + 1 
                        ? URLDecoder.decode(pair.substring(idx + 1), "UTF-8") : "";
                    parameters.put(key, value);
                } catch (UnsupportedEncodingException e) {
                    e.printStackTrace();
                }
            }
        }
        
        // Parse POST body if present
        if ("POST".equals(exchange.getRequestMethod())) {
            try {
                InputStream is = exchange.getRequestBody();
                BufferedReader reader = new BufferedReader(new InputStreamReader(is, "UTF-8"));
                StringBuilder body = new StringBuilder();
                String line;
                while ((line = reader.readLine()) != null) {
                    body.append(line);
                }
                
                String bodyStr = body.toString();
                if (bodyStr.contains("&")) {
                    String[] pairs = bodyStr.split("&");
                    for (String pair : pairs) {
                        int idx = pair.indexOf("=");
                        if (idx > 0) {
                            String key = URLDecoder.decode(pair.substring(0, idx), "UTF-8");
                            String value = pair.length() > idx + 1 
                                ? URLDecoder.decode(pair.substring(idx + 1), "UTF-8") : "";
                            parameters.put(key, value);
                        }
                    }
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
    
    @Override
    public String getParameter(String name) {
        return parameters.get(name);
    }
    
    @Override
    public HttpSession getSession() {
        return new SimpleHttpSession();
    }
}