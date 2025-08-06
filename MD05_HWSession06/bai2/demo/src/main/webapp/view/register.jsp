<%--
  Created by IntelliJ IDEA.
  User: leviethoang
  Date: 2025/08/06
  Time: 17:23
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>REGISTER</title>
</head>
<body>
<p>${error}</p>
<form action="/register" method="post">
    <label for="username">Username</label>
    <input type="text" id="username" name="username">
    <label for="email">Email</label>
    <input type="email" id="email" name="email">
    <label for="phone">Phone</label>
    <input type="text" id="phone" name="phone">
    <button>submit </button>
</form>
</body>
</html>
