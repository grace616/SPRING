<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">

</head>
<body>
<% Integer id=(Integer)session.getAttribute("residentId"); %>
<form method="post" action="Raisecomplaint" class="container">
<div class=" d-flex justify-content-center align-items-center mt-5">
<div class="card p-4 shadow-sm bg-light-subtle" style="width: 350px;">
	<input type="hidden" placeholder="Enter Name" name="residentId" value="<%=id %>" class="form-control mb-2" >

	<label for="email" class="form-check-label">Email: </label>
	<input type="email" placeholder="Enter Name" name="email" class="form-control mb-2" required>
	
	<label for="email" class="form-check-label">PhoneNumber: </label>
	<input type="number" placeholder="Enter phoneNumber" maxlength="10" name="phoneNumber" class="form-control mb-2" required>
	
	<label for="email" class="form-check-label">Select Category: </label>
	<select class="form-select" name="complaintName" required>
		<option>Water Issue</option>
		<option >Electricity Issue</option>
		<option >Floor Issue</option>
		<option >Other Issue</option>
	</select>
	
	<label for="email" class="form-check-label">Description: </label>
	<textarea rows="5" cols="50" name="description" class="form-control mb-2" required></textarea>
	
	
	<button type="submit" class="btn btn-outline-success w-100">Submit</button>
	</div>
	</div>
</form>

</body>
</html>