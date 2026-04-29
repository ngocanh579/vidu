<%--
  Created by IntelliJ IDEA.
  User: Welcome to Windows10
  Date: 04/29/2026
  Time: 12:51 PM
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<html>
<head>
  <title>Thêm thuê trọ</title>
  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>

<body class="container mt-4">

<h3 class="text-primary">Tạo mới thuê trọ</h3>

<form action="${pageContext.request.contextPath}/thueTro" method="post">

  <input type="hidden" name="action" value="create">

  <div class="mb-2">
    <label>Tên người thuê</label>
    <input type="text" name="tenNguoiThue" class="form-control">
  </div>

  <div class="mb-2">
    <label>Số điện thoại</label>
    <input type="text" name="soDienThoai" class="form-control">
  </div>

  <div class="mb-2">
    <label>Ngày thuê</label>
    <input type="date" name="ngayThue" class="form-control">
  </div>

  <div class="mb-2">
    <label>Hình thức thanh toán</label>
    <select name="thanhtoan_id" class="form-select">
      <c:forEach var="tt" items="${listThanhToan}">
        <option value="${tt.id}">${tt.tenThanhToan}</option>
      </c:forEach>
    </select>
  </div>

  <div class="mb-2">
    <label>Ghi chú</label>
    <input type="text" name="ghiChu" class="form-control">
  </div>

  <button class="btn btn-success">Lưu</button>
  <a href="thueTro" class="btn btn-secondary">Hủy</a>

</form>

</body>
</html>
