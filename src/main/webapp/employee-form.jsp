<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>${title}</title>
    <style>
        body { font-family: Arial, sans-serif; background-color: #f8f9fa; display: flex; justify-content: center; padding-top: 50px; }
        .form-container { width: 380px; background: white; padding: 25px; border-radius: 5px; box-shadow: 0 2px 10px rgba(0,0,0,0.1); }
        h3 { text-align: center; margin-top: 0; color: #333; }
        .form-group { margin-bottom: 15px; }
        .form-group label { display: block; font-size: 14px; margin-bottom: 5px; color: #555; }
        .form-group input { width: 100%; padding: 8px; box-sizing: border-box; border: 1px solid #ccc; border-radius: 4px; }
        .form-group input:disabled { background-color: #e9ecef; }
        .error-msg { color: #dc3545; font-size: 13px; margin-top: 5px; display: block; }
        .btn-group { display: flex; gap: 10px; margin-top: 20px; }
        .btn { flex: 1; padding: 10px; border: none; border-radius: 4px; cursor: pointer; font-weight: bold; text-align: center; text-decoration: none; }
        .btn-submit { background-color: #6c757d; color: white; }
        .btn-submit:hover { background-color: #5a6268; }
        .btn-back { background-color: #e9ecef; color: #333; font-size: 14px; line-height: 20px; }
        .btn-back:hover { background-color: #ddd; }
    </style>
</head>
<body>

<div class="form-container">
    <h3>${title}</h3>
    
    <c:if test="${not empty error}">
        <span class="error-msg" style="text-align: center; margin-bottom: 10px;">${error}</span>
    </c:if>

    <form action="${pageContext.request.contextPath}/employees/${actionPath}" method="POST">
        <div class="form-group">
            <label>Mã nhân viên:</label>
            <input type="text" name="empCode" value="<c:out value='${employee.empCode}'/>" 
                   required placeholder="Ví dụ: NV001"
                   ${isEdit ? 'readonly style="background-color: #e9ecef;"' : ''}>
        </div>

        <div class="form-group">
            <label>Họ và tên:</label>
            <input type="text" name="fullName" value="<c:out value='${employee.fullName}'/>" 
                   required placeholder="Nhập họ tên...">
        </div>

        <div class="form-group">
            <label>Email:</label>
            <input type="email" name="email" value="<c:out value='${employee.email}'/>" 
                   required placeholder="name@example.com">
        </div>

        <div class="btn-group">
            <button type="submit" class="btn btn-submit">${isEdit ? 'Lưu' : 'Thêm'}</button>
            <a href="${pageContext.request.contextPath}/employees" class="btn btn-back">Quay lại</a>
        </div>
    </form>
</div>

</body>
</html>