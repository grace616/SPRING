package com.model.controller;

import java.io.IOException;

import com.dao.ResidentDao;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

public class Login extends HttpServlet{
	
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		String email = req.getParameter("email");
		
		ResidentDao residentDao = new ResidentDao();
		
		int residentId = residentDao.findResidentByEmail(email);
		HttpSession session = req.getSession();
		session.setAttribute("residentId", residentId);
		System.out.println("residentId"+ residentId);
		RequestDispatcher dispatcher = req.getRequestDispatcher("home.jsp");
		dispatcher.forward(req, resp);
	}

}
