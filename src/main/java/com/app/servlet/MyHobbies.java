package com.app.servlet;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


public class MyHobbies extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		request.setCharacterEncoding("UTF-8");
		response.setContentType("text/html; charset=utf-8;");
		
		/*
		 * PrintWriter out = response.getWriter(); 
		 * String hobby = request.getParameter("hobbyName"); 
		 * out.print(hobby); 
		 * out.close();
		 */
		
		PrintWriter out = response.getWriter(); 
		String[] hobby = request.getParameterValues("hobbyName");
		if (hobby != null) {
		    for (String h : hobby) {
		    	out.println(h + " ");
		    }
		} 
		out.close();
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doGet(request, response);
	}

}
