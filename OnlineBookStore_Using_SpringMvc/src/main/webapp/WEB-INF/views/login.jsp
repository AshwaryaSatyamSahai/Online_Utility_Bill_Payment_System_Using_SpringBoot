<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<h2>USER LOGIN</h2><br><br>
	<form action="loginhere" method="post">
		EMAIL ID : <input type="email" name="email" required><br>
		<br> PASSWORD : <input type="password" name="password" required><br>
		<br> <input type="submit" value="LOGIN">
	</form>

	<c:if test="${not empty error}">
		<p style="color: red;">${error}</p>
	</c:if>


</body>
</html>
















