package com.demo.servlet;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.GenericServlet;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;

public class GenericServletClass extends GenericServlet {

	@Override
	public void service(ServletRequest req, ServletResponse res) throws ServletException, IOException {
		
		String email=req.getParameter("email");
		String pass=req.getParameter("pass");
		
		PrintWriter out=res.getWriter();
        out.println("<html><body>");
        
        
        if("vaishnavisamangave0211@gmail.com".equals(email) && "vaishu".equals(pass)) {
        	out.println("<h2>Welcome to GenericServlet </h2>");
        	out.println("Succesfull login");
        	out.println("<p>Email entered: " + email + "</p>");
        	
        	
        }
        else {
        	out.println("Error");
        }
		
		
	}

}
