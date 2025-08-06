<%--
  Created by IntelliJ IDEA.
  User: leviethoang
  Date: 2025/08/06
  Time: 17:38
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Thêm nhân viên</title>
</head>
<body>
<h2>Thêm mới nhân viên</h2>
<form action="employees" method="post">
    <label>Tên:</label><br>
    <input type="text" name="name" required><br>
    <label>Email:</label><br>
    <input type="email" name="email" required><br>
    <label>Vị trí:</label><br>
    <input type="text" name="position" required><br><br>
    <input type="submit" value="Thêm">
</form>
</body>
</html>

