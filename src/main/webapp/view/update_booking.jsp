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
<%@ page import="com.travel.model.Booking" %>
<%
Booking b = (Booking)request.getAttribute("booking");
%>

<form action="${pageContext.request.contextPath}/UpdateBookingServlet" method="post">

<input type="hidden" name="bookingId" value="<%=b.getBookingId()%>">

Customer Name:
<input type="text" name="customerName" value="<%=b.getCustomerName()%>"><br>

Destination:
<input type="text" name="destination" value="<%=b.getDestination()%>"><br>

Travel Date:
<input type="date" name="travelDate" value="<%=b.getTravelDate()%>"><br>

Package Price:
<input type="number" name="packagePrice" value="<%=b.getPackagePrice()%>"><br>

<input type="submit" value="Update Booking">
</form>

</body>
</html>