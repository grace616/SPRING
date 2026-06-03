<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">

<title>Insert title here</title>
</head>
<body>
<%Integer id=(Integer)session.getAttribute("residentId");
System.out.println("id "+id);
%> 

<div class="d-flex justify-content-evenly" style="margin-top:150px;">
<form id="complaintForm" method="post" action="complaint">
    <input type="hidden" name="residentId" value="<%=id%>">
</form>
<a href="#" class="card-link" style="text-decoration:none;" onclick="document.getElementById('complaintForm').submit();">
	<div class="card" style="width: 18rem;">
	
		<div class="card-body ">
			<div class="card-title"> 
				<h5>Raise a Complaint</h5>
			</div>
			
			<div class="card-text">Encountered an issue in the community? Let us know by raising a complaint. 
				Together, we can maintain a safe, clean, and comfortable living environment.
				
			</div>
		</div>
	</div>
</a>

<a href="viewComplaints" class="card-link" style="text-decoration:none;">
	<div class="card" style="width: 18rem;">
		<div class="card-body">
			<div class="card-title"> 
				<h5>View Complaints</h5>
			</div>
			
			<div class="card-text">Stay informed about ongoing issues in the community. 
			Track complaints that are currently under review or in progress and monitor their resolution status.
			</div>
		</div>
	</div>
</a>

<a href="viewComplaints" class="card-link" style="text-decoration:none;">
	<div class="card" style="width: 18rem;">
		<div class="card-body">
			<div class="card-title"> 
				<h5>Complaint's History</h5>
			</div>
			
			<div class="card-text">View all resolved complaints and their resolution details.
			 Stay informed about previously reported issues and the actions taken to address them.
			</div>
		</div>
	</div>
</a>
</div>

</body>
</html>