<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Chi tiết nhân viên</title>
    <style>
        body { font-family: Arial, sans-serif; background-color: #f8f9fa; display: flex; justify-content: center; padding-top: 60px; }
        .detail-card { width: 350px; background: white; padding: 25px; border-radius: 5px; box-shadow: 0 2px 8px rgba(0,0,0,0.1); }
        h3 { margin-top: 0; color: #333; }
        .info-line { margin-bottom: 12px; font-size: 15px; color: #444; }
        .info-line span { font-weight: bold; color: #111; }
        .btn-back { display: inline-block; margin-top: 15px; color: #007bff; text-decoration: none; font-size: 14px; }
        .btn-back:hover { text-decoration: underline; }
    </style>
</head>
<body>

<div class="detail-card">
    <h3>Chi tiết nhân viên</h3>
    <div class="info-line">Mã: <span><c:out value="${employee.empCode}"/></span></div>
    <div class="info-line">Họ tên: <span><c:out value="${employee.fullName}"/></span></div>
    <div class="info-line">Email: <span><c:out value="${employee.email}"/></span></div>
    
    <a href="${pageContext.request.contextPath}/employees" class="btn-back">Quay lại</a>
</div>

</body>
</html>