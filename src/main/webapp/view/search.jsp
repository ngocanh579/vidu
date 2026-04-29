<%--
  Created by IntelliJ IDEA.
  User: Welcome to Windows10
  Date: 04/29/2026
  Time: 12:52 PM
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<html>
<head>
    <title>Tìm kiếm thuê trọ</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>

<body class="container mt-4">

<h3 class="text-primary">Tìm kiếm thuê trọ</h3>

<form method="get" action="${pageContext.request.contextPath}/thueTro" class="row mb-3">
    <input type="hidden" name="action" value="search">

    <div class="col-10">
        <input type="text" name="keyword"
               class="form-control"
               placeholder="Nhập mã, tên hoặc SĐT...">
    </div>

    <div class="col-2">
        <button class="btn btn-primary w-100">Tìm</button>
    </div>
</form>

<!-- RESULT -->
<table class="table table-bordered text-center">
    <tr class="table-dark">
        <th>Mã</th>
        <th>Tên</th>
        <th>SĐT</th>
        <th>Ngày</th>
    </tr>

    <c:forEach var="item" items="${list}">
        <tr>
            <td>PT-${item.id}</td>
            <td>${item.tenNguoiThue}</td>
            <td>${item.soDienThoai}</td>
            <td>${item.ngayThue}</td>
        </tr>
    </c:forEach>
</table>

<a href="thueTro" class="btn btn-secondary">Quay lại</a>

</body>
</html>
