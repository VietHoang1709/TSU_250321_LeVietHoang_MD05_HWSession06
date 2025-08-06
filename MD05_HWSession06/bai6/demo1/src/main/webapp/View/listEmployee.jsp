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
  <title>Danh sách nhân viên</title>
</head>
<body>
<h2>Danh sách nhân viên</h2>
<a href="employees/add">Thêm nhân viên mới</a>
<table border="1">
  <tr>
    <th>Tên</th>
    <th>Email</th>
    <th>Vị trí</th>
  </tr>
  <c:forEach items="${employees}" var="emp">
    <tr>
      <td>${emp.name}</td>
      <td>${emp.email}</td>
      <td>${emp.position}</td>
    </tr>
  </c:forEach>
</table>
</body>
</html>

