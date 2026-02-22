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
<%@ page import="java.util.*,com.travel.model.Booking" %>
<table border="1">
<tr>
    <th>S.No.</th>
    <th>Booking ID</th>
    <th>Name</th>
    <th>Destination</th>
    <th>Date</th>
    <th>Price</th>
    <th>Action</th>
</tr>
<%
List<Booking> list = (List<Booking>)request.getAttribute("list");
int sno = 1; // serial number
for(Booking b : list){
%>
<tr>
    <td><%=sno++%></td>
    <td><%=b.getBookingId()%></td>
    <td><%=b.getCustomerName()%></td>
    <td><%=b.getDestination()%></td>
    <td><%=b.getTravelDate()%></td>
    <td><%=b.getPackagePrice()%></td>
    <td>
        <a href="${pageContext.request.contextPath}/UpdateBookingServlet?id=<%=b.getBookingId()%>">Edit</a> |
        <a href="${pageContext.request.contextPath}/DeleteBookingServlet?id=<%=b.getBookingId()%>" onclick="return confirm('Are you sure?')">Delete</a>
    </td>
</tr>
<% } %>
</table>


</body>
</html>