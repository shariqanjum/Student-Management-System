<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" isELIgnored="false"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>

<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-sRIl4kxILFvY47J16cr9ZwB07vP4J8+LH7qKQnuqkuIAvNWLzeN8tE5YBujZqJLB" crossorigin="anonymous">

<Link rel="stylesheet" type="text/css" href="/student-management/URLToReachResourcesFolder/css/my-style-sheet.css">

</head>
<body >

	<div class="container">	
	<h1 align ="center"> What's in the Box</h1>
	
	<form action="showAddStudentPage">
	<input type="submit" value="ADD" class="btn btn-primary">
	
	</form>
	
	<table border="1" class="table table-striped">
	<thead>
	<tr>
	<td>id</td> 
	<td>name</td>
	<td>mobile</td>
	<td>country</td>
	</tr>
	</thead>
	
	<c:forEach var="students" items ="${students}">
	<tr>
	<td> ${students.id}  </td>
	<td> ${students.name} </td>
	<td> ${students.mobile} </td>
	<td> ${students.country} </td>
	<td><a href="/student-management/updateStudent?userID=${students.id}"> Update </a></td>
	<td><a href="/student-management/deleteStudent?userID=${students.id}" onclick="confirm('Are you sure you want to delete this student?')"> Delete </a></td>
	</tr>
	</c:forEach>
	
	</table>
	<img alt =" fake photo" src="/student-management/URLToReachImagesFolder/seven-ending-box.jpg">
	
	</div>

</body>
</html>