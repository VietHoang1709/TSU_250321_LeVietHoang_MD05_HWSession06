<%--
  Created by IntelliJ IDEA.
  User: leviethoang
  Date: 2025/08/06
  Time: 16:54
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>ADD PRODUCT!!!</title>
</head>
<body>
<form action="/products" method="post">
  <label for="id">ID</label>
  <input type="number" name="id" id="id">
  <label for="name">Name</label>
  <input type="text" name="name" id="name">
  <label for="price">Price</label>
  <input type="number" name="price" id="price">
  <label for="desc">ID</label>
  <input type="text" name="desc" id="desc">
  <label for="image">ID</label>
  <input type="text" name="image" id="image">
</form>
</body>
</html>
