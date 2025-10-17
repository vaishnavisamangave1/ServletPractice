package com.demo.servlet;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
//Using Annotations

@WebServlet("/HttpServlet1")
public class HttpServlet1 extends HttpServlet {
	
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		// TODO Auto-generated method stub
		
		String email=req.getParameter("email");
		String pass=req.getParameter("pass");
		String search1=req.getParameter("search");
		
		//redirect to the external website
       // resp.sendRedirect("https://www.youtube.com/results?search_query=" + search1);

	    //requestDispatcher
		
		//will dispatch the request to other resource within same application
		
		
		PrintWriter out=resp.getWriter();
		
		if("vaishnavisamangave0211@gmail.com".equals(email) && "vaishu".equals(pass)) {
			/*out.println("Welcome TO HttpServlet ");
			out.println("credencials are correct");
			
			out.println("email::"+email);
			out.println("password::"+pass);*/
			RequestDispatcher rd=req.getRequestDispatcher("rdRfer.html");
			rd.forward(req, resp);   // Forward request to another resource

		}
		else {
			out.println("error");
			RequestDispatcher rd=req.getRequestDispatcher("index.html");
			rd.forward(req,resp);
		}
		//super.doPost(req, resp);
	}

}
