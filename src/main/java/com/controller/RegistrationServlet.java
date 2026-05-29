package com.controller;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import com.dao.UserDAO;
import com.model.User;
import com.util.ValidationUtil;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/register")
public class RegistrationServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private UserDAO userDAO = new UserDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        request.getRequestDispatcher("register.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        // Đặt encoding tránh lỗi tiếng Việt font chữ
        request.setCharacterEncoding("UTF-8");
        
        // Lấy dữ liệu tối ưu từ Form
        String fullname = request.getParameter("fullname");
        String email = request.getParameter("email");
        String gender = request.getParameter("gender");
        String major = request.getParameter("major");
        String ageStr = request.getParameter("age");

        // Khởi tạo Map chứa lỗi theo yêu cầu hướng dẫn
        Map<String, String> errors = new HashMap<>();

        // 1. Kiểm tra Họ tên
        if (fullname == null || fullname.trim().isEmpty()) {
            errors.put("fullname", "Họ tên không được để trống hoặc chỉ có khoảng trắng!");
        }

        // 2. Kiểm tra Email
        if (email == null || email.trim().isEmpty()) {
            errors.put("email", "Email không được để trống!");
        } else if (!ValidationUtil.isValidEmail(email)) {
            errors.put("email", "Email phải đúng định dạng (ví dụ: abc@domain.com)!");
        }

        // 3. Kiểm tra Giới tính
        if (gender == null || gender.isEmpty()) {
            errors.put("gender", "Vui lòng chọn giới tính!");
        }

        // 4. Kiểm tra Chuyên ngành
        if (major == null || major.equals("Chọn chuyên ngành")) {
            errors.put("major", "Vui lòng chọn một chuyên ngành hợp lệ!");
        }

        // 5. Kiểm tra Tuổi (sử dụng try...catch bọc ép kiểu String sang Int)
        Integer age = null;
        if (ageStr != null && !ageStr.trim().isEmpty()) {
            try {
                age = Integer.parseInt(ageStr.trim());
                if (age < 18 || age > 60) {
                    errors.put("age", "Tuổi phải nằm trong khoảng từ 18 đến 60!");
                }
            } catch (NumberFormatException e) {
                errors.put("age", "Tuổi nhập vào phải là một con số!");
            }
        }

        // BIỆN PHÁP XỬ LÝ KHI CÓ LỖI HOẶC THÀNH CÔNG
        if (!errors.isEmpty()) {
            // Trả Map lỗi và thông tin cũ về lại form đăng ký
            request.setAttribute("errors", errors);
            request.setAttribute("oldUser", new User(fullname, email, gender, major, age));
            request.getRequestDispatcher("register.jsp").forward(request, response);
        } else {
            // Khởi tạo thực thể JavaBean
            User user = new User(fullname, email, gender, major, age);
            
            // Thực hiện ghi dữ liệu xuống MySQL database bằng DAO
            boolean isSaved = userDAO.insertUser(user);
            
            if (isSaved) {
                // Đẩy đối tượng user qua trang kết quả hiển thị bằng EL
                request.setAttribute("user", user);
                request.getRequestDispatcher("result.jsp").forward(request, response);
            } else {
                errors.put("database", "Lỗi hệ thống: Không thể lưu thông tin vào cơ sở dữ liệu!");
                request.setAttribute("errors", errors);
                request.getRequestDispatcher("register.jsp").forward(request, response);
            }
        }
    }
}