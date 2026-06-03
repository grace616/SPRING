package com.model;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name="complaints")
public class Complaints {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Integer ComplaintId;
	
	private String email;
	
	private long phoneNumber;
	
	
	private String complaintName;
	
	
	private String description;
	
	private String status;
	
	
	@ManyToOne(cascade = CascadeType.ALL)
	@JoinColumn(name="resident_id")
	private Resident resident;


	public Complaints() {
		super();
	}

	

	@Override
	public String toString() {
		return "Complaints [ComplaintId=" + ComplaintId + ", complaintName=" + complaintName + ", description=" + description
				+ ", status=" + status + "]";
	}



	public Complaints(Integer complaintId, String complaintName, String category, String status, Resident resident) {
		super();
		ComplaintId = complaintId;
		this.complaintName = complaintName;
		this.description = category;
		this.status = status;
		this.resident = resident;
	}

	


	public String getEmail() {
		return email;
	}



	public void setEmail(String email) {
		this.email = email;
	}





	public long getPhoneNumber() {
		return phoneNumber;
	}



	public void setPhoneNumber(long phoneNumber) {
		this.phoneNumber = phoneNumber;
	}



	public Integer getComplaintId() {
		return ComplaintId;
	}


	public void setComplaintId(Integer complaintId) {
		ComplaintId = complaintId;
	}


	public String getComplaintName() {
		return complaintName;
	}


	public void setComplaintName(String complaintName) {
		this.complaintName = complaintName;
	}


	public String getDescription() {
		return description;
	}


	public void setDescription(String category) {
		this.description = category;
	}


	public String getStatus() {
		return status;
	}


	public void setStatus(String status) {
		this.status = status;
	}


	public Resident getResident() {
		return resident;
	}


	public void setResident(Resident resident) {
		this.resident = resident;
	}
	
	
	
	
	
	
	
	

}
