package com.model.controller;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import com.dao.ComplaintsDao;
import com.dao.ResidentDao;
import com.model.Complaints;
import com.model.Resident;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

public class ComplaintFile extends HttpServlet{
	
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		

		int residentId =Integer.parseInt(req.getParameter("residentId"));
		
		ResidentDao residentDao = new ResidentDao();
		Resident resident = residentDao.findResident(residentId);
		
		HttpSession session = req.getSession();
		session.setAttribute("residentId", resident.getResidentId());
		
		RequestDispatcher dispatcher = req.getRequestDispatcher("ComplaintFile.jsp");
		dispatcher.forward(req, resp);
		
	}
	
}
