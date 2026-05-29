<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Danh sách nhân viên</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 30px; background-color: #f8f9fa; }
        .container { max-width: 900px; margin: auto; background: white; padding: 20px; border-radius: 6px; box-shadow: 0 2px 8px rgba(0,0,0,0.1); }
        .header-box { display: flex; justify-content: space-between; align-items: center; margin-bottom: 20px; }
        h2 { margin: 0; color: #333; }
        .btn-add { background-color: #007bff; color: white; text-decoration: none; padding: 8px 15px; border-radius: 4px; font-weight: bold; }
        .btn-add:hover { background-color: #0056b3; }
        table { width: 100%; border-collapse: collapse; background: white; }
        th, td { border: 1px solid #dee2e6; padding: 12px; text-align: left; }
        th { background-color: #f1f1f1; font-weight: bold; }
        tr:hover { background-color: #f8f9fa; }
        .action-links a { text-decoration: none; font-size: 14px; margin-right: 8px; color: #007bff; }
        .action-links a:hover { text-decoration: underline; }
        .btn-delete-link { background: none; border: none; color: #dc3545; cursor: pointer; font-size: 14px; padding: 0; font-family: inherit; }
        .btn-delete-link:hover { text-decoration: underline; }
    </style>
    <script type="text/javascript">
        // Client-side validation: Hiển thị hộp thoại xác nhận đồng ý xóa trước khi submit form POST
        function confirmDelete(empCode) {
            if (confirm("Bạn có chắc chắn muốn xóa nhân viên mang mã số " + empCode + " không?")) {
                document.getElementById("delete-form-" + empCode).submit();
            }
        }
    </script>
</head>
<body>

<div class="container">
    <div class="header-box">
        <h2>Danh sách nhân viên</h2>
        <a href="${pageContext.request.contextPath}/employees/create" class="btn-add">+ Thêm mới</a>
    </div>

    <table>
        <thead>
            <tr>
                <th>Code</th>
                <th>Họ tên</th>
                <th>Email</th>
                <th>Actions</th>
            </tr>
        </thead>
        <tbody>
            <c:choose>
                <c:when test="${not empty employeeList}">
                    <c:forEach var="emp" items="${employeeList}">
                        <tr>
                            <td><c:out value="${emp.empCode}"/></td>
                            <td><c:out value="${emp.fullName}"/></td>
                            <td><c:out value="${emp.email}"/></td>
                            <td class="action-links">
                                <a href="${pageContext.request.contextPath}/employees/view?code=${emp.empCode}">View</a> | 
                                <a href="${pageContext.request.contextPath}/employees/edit?code=${emp.empCode}">Edit</a> | 
                                
                                <form id="delete-form-${emp.empCode}" action="${pageContext.request.contextPath}/employees/delete" method="POST" style="display:inline;">
                                    <input type="hidden" name="empCode" value="${emp.empCode}">
                                    <button type="button" class="btn-delete-link" onclick="confirmDelete('${emp.empCode}')">Delete</button>
                                </form>
                            </td>
                        </tr>
                    </c:forEach>
                </c:when>
                <c:otherwise>
                    <tr>
                        <td colspan="4" style="text-align: center; color: #888;">Hệ thống chưa có nhân viên nào. Hãy nhấn Thêm Mới!</td>
                    </tr>
                </c:otherwise>
            </c:choose>
        </tbody>
    </table>
</div>

</body>
</html>