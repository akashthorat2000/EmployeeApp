<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>

	<h1>Employee Form</h1>
	
	<form:form action="save" method="post" modelAttribute="emp">
	ID: <form:input path="id"/><br>
	NAME: <form:input path="name"/><br>
	SALARY: <form:input path="salary"/><br>
	CITY: <form:input path="city"/><br>
	STATE: <form:input path="state"/><br>
	PIN CODE: <form:input path="pincode"/><br>
	
	<input type="submit" value="SAVE"><br>
	
	</form:form>
</body>
</html>