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

	<h2>SEARCH FOR YOUR BOOKS HERE...</h2>
	<br>
	<br>
	<form action="search" method="get">
		ENTER THE BOOK TITLE : <input type="text" name="title"> <input
			type="submit" value="SEARCH">
	</form>
	<br>
	<br>
	<c:if test="${not empty books}">
		<h3>SEARCH RESULTS :</h3>
		<br>
		<ul>
			<c:forEach var="book" items="${books}">
				<li>${book.title}- ${book.category} - ${book.price} - ${book.rating}
					<form action="addToCart" method="post" style="display: inline;">
						<input type="hidden" name="bookid" value="${book.id}"> 
						<input type="submit" value="ADD TO CART">
					</form>
				</li>
			</c:forEach>
		</ul>
	</c:if>
	
	<br><br>
	<a href="cart">VIEW CART</a>

</body>
</html>









