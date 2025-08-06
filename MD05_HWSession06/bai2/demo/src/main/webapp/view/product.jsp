<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%--
  Created by IntelliJ IDEA.
  User: leviethoang
  Date: 2025/08/06
  Time: 16:40
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>ProductList</title>
</head>
<body>
    <h1>Danh sach san pham</h1>
    <hr/>
    <c:forEach items="products" var="product">
        <p>${product.id}</p>
        <p>${product.name}</p>
        <p>${product.price}</p>
        <p>${product.description}</p>
        <p>${product.image}</p>
        <br/>
    </c:forEach>
</body>
</html>
