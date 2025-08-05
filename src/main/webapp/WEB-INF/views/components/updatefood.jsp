<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<html>
<head>
    <title>Update Food</title>
</head>
<body>
    <h2>Update Food Item</h2>
    <form action="/foods/update" method="post">
        <input type="hidden" name="id" value="${food.id}">
        Name: <input type="text" name="name" value="${food.name}" required><br>
        Price: <input type="number" name="price" value="${food.price}" required><br>
        Category: <input type="text" name="category" value="${food.category}" required><br>
        <button type="submit">Update</button>
    </form>
</body>
</html>
