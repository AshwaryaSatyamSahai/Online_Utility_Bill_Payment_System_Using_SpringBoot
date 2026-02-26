<%@page import="com.jsp.Dto.Book"%>
<%@page import="java.util.List"%>
<%@page import="com.jsp.Dto.User"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>


<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<%
	User loggedUser = (User) session.getAttribute("user");
	List<Book> cart = (loggedUser != null) ? loggedUser.getCart() : null;
	%>

	<h2>YOUR CART</h2>
	<br>
	<br>
	<%
	if (cart == null) {
	%>
	<p>YOUR CART IS EMPTY</p>
	<%
	} 
	
	else {
	%>
	<b>
		<ul>
			<%
			double total = 0;
			for (Book book : cart) {
				total = total + book.getPrice();
			%>
			<li><%=book.getTitle()%> - <%=book.getPrice()%></li>
			<%
			}
			%>
		</ul>	
		<p>
			TOTAL : Rs. <%=total%>
		</p>
	</b>
	<form action="placeOrder" method="post">
		<input type="submit" value="PLACE ORDER">
	</form>

	<%
	}
	%>
	<br>
	<br>
	<a href="home">BACK TO HOME</a>
	<br>
	<br>
	<a href="logout">LOGOUT</a>

</body>
</html>














