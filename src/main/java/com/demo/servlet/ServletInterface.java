package com.demo.servlet;



import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.*;

public class ServletInterface implements Servlet {

    ServletConfig config = null;

    public ServletInterface() {
        System.out.println("1️⃣ Constructor called — Servlet object created");
    }

    @Override
    public void init(ServletConfig config) throws ServletException {
        this.config = config;
        System.out.println("2️⃣ init() called — Servlet initialized");
    }

    @Override
    public void service(ServletRequest req, ServletResponse res) throws ServletException, IOException {
        System.out.println("3️⃣ service() called — Processing request");

        res.setContentType("text/html");
        PrintWriter out = res.getWriter();
        out.println("<h3>Servlet is Running Successfully!</h3>");
    }

    @Override
    public void destroy() {
        System.out.println("4️⃣ destroy() called — Servlet destroyed");
    }

    @Override
    public ServletConfig getServletConfig() {
        System.out.println("getServletConfig() called");
        return config;
    }

    @Override
    public String getServletInfo() {
        System.out.println("getServletInfo() called");
        return "This is a demo servlet implementing Servlet interface";
    }
}

