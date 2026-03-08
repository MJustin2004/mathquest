package com.mathquest.util;

import javax.servlet.http.*;
import java.util.*;

public class SimpleHttpSession implements HttpSession {
    
    private Map<String, Object> attributes = new HashMap<>();
    
    @Override
    public void setAttribute(String name, Object value) {
        attributes.put(name, value);
    }
    
    @Override
    public Object getAttribute(String name) {
        return attributes.get(name);
    }
    
    // Minimal implementation - other methods not needed
    @Override public long getCreationTime() { return 0; }
    @Override public String getId() { return "simple-session"; }
    @Override public long getLastAccessedTime() { return 0; }
    @Override public ServletContext getServletContext() { return null; }
    @Override public void setMaxInactiveInterval(int interval) { }
    @Override public int getMaxInactiveInterval() { return 0; }
    @Override public HttpSessionContext getSessionContext() { return null; }
    @Override public Object getValue(String name) { return getAttribute(name); }
    @Override public Enumeration<String> getAttributeNames() { return Collections.enumeration(attributes.keySet()); }
    @Override public String[] getValueNames() { return attributes.keySet().toArray(new String[0]); }
    @Override public void putValue(String name, Object value) { setAttribute(name, value); }
    @Override public void removeAttribute(String name) { attributes.remove(name); }
    @Override public void removeValue(String name) { removeAttribute(name); }
    @Override public void invalidate() { attributes.clear(); }
    @Override public boolean isNew() { return false; }
}
