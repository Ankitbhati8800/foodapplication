<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %> 

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Food List</title>
</head>
<body>
    <h2>Available Food Items</h2>
    <table border="1">
        <tr>
            <th>ID</th>
            <th>Name</th>
            <th>Price</th>
            <th>Category</th>
        </tr>
        <c:forEach var="food" items="${foods}">
            <tr>
                <td>${food.id}</td>
                <td>${food.name}</td>
                <td>${food.price}</td>
                <td>${food.category}</td>
            </tr>
        </c:forEach>
    </table>
    <br>
    <a href="index.jsp">Go to Home</a>
</body>
</html>
