<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>My Orders</title>
</head>
<body>
    <h2>My Orders</h2>
    
    <table border="1">
        <tr>
            <th>Order ID</th>
            <th>Food Item</th>
            <th>Price</th>
            <th>Order Time</th>
        </tr>
        <c:forEach items="${orders}" var="order">
            <tr>
                <td>${order.id}</td>
                <td>${order.foodItem}</td>
                <td>${order.price}</td>
                <td>${order.orderTime}</td>
            </tr>
        </c:forEach>
    </table>
    
    <br>
    <a href="index.jsp">Go to Home</a>
</body>
</html>
