<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<html>
<head>
  <title>Quản lý thuê trọ</title>

  <!-- Bootstrap -->
  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">

  <!-- SweetAlert2 -->
  <script src="https://cdn.jsdelivr.net/npm/sweetalert2@11"></script>
</head>

<body class="container mt-4">

<h2 class="text-center text-primary mb-4">Quản lý thuê trọ</h2>

<!-- 🔥 BUTTON -->
<div class="mb-3 d-flex gap-2">

  <a href="${pageContext.request.contextPath}/thueTro?action=create"
     class="btn btn-success">
    + Tạo mới
  </a>

</div>

<!-- 🔍 SEARCH -->
<form method="get"
      action="${pageContext.request.contextPath}/thueTro"
      class="row mb-3">

  <input type="hidden" name="action" value="search">

  <div class="col-10">
    <input type="text"
           name="keyword"
           placeholder="Tìm theo mã, tên, SĐT..."
           class="form-control">
  </div>

  <div class="col-2">
    <button class="btn btn-primary w-100">
      Tìm kiếm
    </button>
  </div>

</form>

<!-- ❗ ERROR -->
<c:if test="${not empty errors}">
  <div class="alert alert-danger">
    <ul>
      <c:forEach var="e" items="${errors}">
        <li>${e}</li>
      </c:forEach>
    </ul>
  </div>
</c:if>

<!-- 🔥 TABLE + DELETE -->
<form id="deleteForm"
      method="post"
      action="${pageContext.request.contextPath}/thueTro">

  <input type="hidden" name="action" value="delete">

  <table class="table table-bordered table-hover text-center align-middle">

    <thead class="table-dark">
    <tr>
      <th>
        <input type="checkbox" onclick="toggleAll(this)">
      </th>
      <th>Mã phòng</th>
      <th>Tên người thuê</th>
      <th>SĐT</th>
      <th>Ngày thuê</th>
      <th>Thanh toán</th>
      <th>Ghi chú</th>
    </tr>
    </thead>

    <tbody>
    <c:forEach var="item" items="${list}">
      <tr>
        <td>
          <input type="checkbox" name="ids" value="${item.id}">
        </td>
        <td>PT-${item.id}</td>
        <td>${item.tenNguoiThue}</td>
        <td>${item.soDienThoai}</td>
        <td>${item.ngayThue}</td>
        <td>${item.tenThanhToan}</td>
        <td>${item.ghiChu}</td>
      </tr>
    </c:forEach>
    </tbody>

  </table>

  <button type="button"
          class="btn btn-danger"
          onclick="confirmDelete()">
    Xóa đã chọn
  </button>

</form>

<!-- Bootstrap -->
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>

<script>

  function toggleAll(source) {
    let checkboxes = document.getElementsByName('ids');
    for (let i = 0; i < checkboxes.length; i++) {
      checkboxes[i].checked = source.checked;
    }
  }

  function confirmDelete() {
    let checked = document.querySelectorAll('input[name="ids"]:checked');

    if (checked.length === 0) {
      Swal.fire("Chưa chọn!", "Vui lòng chọn ít nhất 1 dòng", "warning");
      return;
    }

    let ids = [];
    checked.forEach(cb => {
      ids.push("PT-" + cb.value);
    });

    Swal.fire({
      title: "Bạn có chắc?",
      text: "Xóa: " + ids.join(", "),
      icon: "warning",
      showCancelButton: true,
      confirmButtonText: "Có, xóa!",
      cancelButtonText: "Hủy"
    }).then((result) => {
      if (result.isConfirmed) {
        document.getElementById("deleteForm").submit();
      }
    });
  }

</script>

</body>
</html>