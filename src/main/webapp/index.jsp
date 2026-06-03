<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Bootstrap in JSP</title>
    <!-- Bootstrap CSS -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.min.css">
       <style>
        body {
            background: url('images/ChatGPT.png') no-repeat center center fixed;
            background-size: cover;
        }
    </style>
</head>


<body class="bg-dark ">

<h2 class="text-center mt-3" style="color:#5CA904">Better Community Faster Resolutions</h2>

<div class=" d-flex justify-content-center align-items-center mt-5">
<div class="card p-4 shadow-sm bg-light-subtle" style="width: 350px;">
<form method="post" action="login" class="container">
<h3 class="text-dark">Register Or Login</h3>
	<label for="email" class="form-check-label">Email: </label>
	    <div class="input-group mb-3">
    <span class="input-group-text">
        <i class="bi bi-lock-fill"></i>
    </span>
	<input type="email" id="email"  class="form-control" name="email" placeholder="Enter Email" required>
</div>
	
	<label for="password" class="form-check-label">Password: </label>
	   <div class="input-group mb-3">
    <span class="input-group-text">
        <i class="bi bi-lock-fill"></i>
    </span>
	<input type="password" id="password" class="form-control" maxlength="10" name="password" placeholder="Enter password" required>
</div>
	
	<div class="text-center">
		<span class="text-center">New User?<a href="register.jsp">Register</a></span> <br>
		
		<button class="btn btn-outline-success w-100"  type="submit">Login</button>
	</div>
</form>
</div>
</div>
</body>
</html>