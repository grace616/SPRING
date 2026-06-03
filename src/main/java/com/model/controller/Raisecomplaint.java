package com.model.controller;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import com.dao.ComplaintsDao;
import com.dao.ResidentDao;
import com.model.Complaints;
import com.model.Resident;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class Raisecomplaint extends HttpServlet {

	
	  @Override protected void doPost(HttpServletRequest req, HttpServletResponse
	  resp) throws ServletException, IOException {
	   
	   String email = req.getParameter("email"); 
	   Integer residentId =  Integer.parseInt(req.getParameter("residentId")); 
	   Long phoneNumber =	Long.parseLong(req.getParameter("phoneNumber")); 
	   String complaintName = req.getParameter("complaintName"); 
	   String description = req.getParameter("description");
	   
	   ResidentDao residentDao = new ResidentDao();
	   
	   
	   
	   
	   Complaints complaint = new Complaints();
	   complaint.setComplaintName(complaintName); complaint.setEmail(email);
	   complaint.setPhoneNumber(phoneNumber); complaint.setDescription(description);
	   complaint.setStatus("pending");
	   
	   List<Complaints> complaints = new ArrayList<>();
	   complaints.add(complaint);
	   
	   Resident resident = residentDao.findResident(residentId);
	   resident.setComplaints(complaints);
	   
	   complaint.setResident(resident);
	   
	   
	   
	   ComplaintsDao complaintsDao = new ComplaintsDao();
	   
	   complaintsDao.saveComplaints(complaint);
	   
	   }
	   
	  

}
