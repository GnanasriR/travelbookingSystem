<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
<link rel="stylesheet" 
      href="${pageContext.request.contextPath}/css/tstyle.css">
</head>
<body>
<h2 style="text-align:center">ADD BOOKING</h2>
<form action="${pageContext.request.contextPath}/AddBookingServlet" method="post">
Customer Name: <input type="text" name="customerName"><br>
Destination: <input type="text" name="destination"><br>
Travel Date: <input type="date" name="travelDate"><br>
Package Price: <input type="number" name="packagePrice"><br>
<input type="submit" value="Add Booking">
</form>

</body>
</html>