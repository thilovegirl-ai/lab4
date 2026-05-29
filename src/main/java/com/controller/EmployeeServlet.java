package com.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

import com.dao.EmployeeDAO;
import com.model.Employee;

@WebServlet(urlPatterns = {
    "/employees", 
    "/employees/create", 
    "/employees/view", 
    "/employees/edit", 
    "/employees/update", 
    "/employees/delete"
})
public class EmployeeServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private EmployeeDAO employeeDAO = new EmployeeDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        String path = request.getServletPath();

        switch (path) {
            case "/employees/create":
                request.setAttribute("actionPath", "create");
                request.setAttribute("title", "Thêm nhân viên");
                request.getRequestDispatcher("/employee-form.jsp").forward(request, response);
                break;

            case "/employees/view":
                showDetail(request, response);
                break;

            case "/employees/edit":
                showEditForm(request, response);
                break;

            case "/employees":
            default:
                listEmployees(request, response);
                break;
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        String path = request.getServletPath();

        switch (path) {
            case "/employees/create":
                processCreate(request, response);
                break;

            case "/employees/update":
                processUpdate(request, response);
                break;

            case "/employees/delete":
                processDelete(request, response);
                break;

            default:
                response.sendRedirect(request.getContextPath() + "/employees");
                break;
        }
    }

    // Tích hợp chức năng Tìm kiếm từ ô Input trên Giao diện
    private void listEmployees(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        String keyword = request.getParameter("searchKeyword");
        List<Employee> list;
        
        if (keyword != null && !keyword.trim().isEmpty()) {
            list = employeeDAO.searchEmployees(keyword.trim());
            request.setAttribute("searchKeyword", keyword); // Giữ lại từ khóa trên ô ô nhập
        } else {
            list = employeeDAO.getAllEmployees();
        }
        
        request.setAttribute("employeeList", list);
        request.getRequestDispatcher("/employee-list.jsp").forward(request, response);
    }

    private void showDetail(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        String code = request.getParameter("code");
        Employee emp = employeeDAO.getEmployeeByCode(code);
        if (emp != null) {
            request.setAttribute("employee", emp);
            request.getRequestDispatcher("/employee-detail.jsp").forward(request, response);
        } else {
            response.sendRedirect(request.getContextPath() + "/employees");
        }
    }

    private void showEditForm(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        String code = request.getParameter("code");
        Employee emp = employeeDAO.getEmployeeByCode(code);
        if (emp != null) {
            request.setAttribute("employee", emp);
            request.setAttribute("actionPath", "update");
            request.setAttribute("title", "Sửa nhân viên");
            request.setAttribute("isEdit", true);
            request.getRequestDispatcher("/employee-form.jsp").forward(request, response);
        } else {
            response.sendRedirect(request.getContextPath() + "/employees");
        }
    }

    private void processCreate(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        String empCode = request.getParameter("empCode");
        String fullName = request.getParameter("fullName");
        String email = request.getParameter("email");

        String error = null;
        if (empCode == null || empCode.trim().isEmpty() || 
            fullName == null || fullName.trim().isEmpty() || 
            email == null || email.trim().isEmpty()) {
            error = "Vui lòng nhập đầy đủ các trường thông tin!";
        } else if (employeeDAO.isEmpCodeExists(empCode.trim())) {
            error = "Mã nhân viên này đã tồn tại trên hệ thống!";
        }

        if (error != null) {
            request.setAttribute("error", error);
            request.setAttribute("employee", new Employee(empCode, fullName, email));
            request.setAttribute("actionPath", "create");
            request.setAttribute("title", "Thêm nhân viên");
            request.getRequestDispatcher("/employee-form.jsp").forward(request, response);
        } else {
            Employee newEmp = new Employee(empCode.trim(), fullName.trim(), email.trim());
            employeeDAO.insertEmployee(newEmp);
            response.sendRedirect(request.getContextPath() + "/employees");
        }
    }

    private void processUpdate(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        String empCode = request.getParameter("empCode"); 
        String fullName = request.getParameter("fullName");
        String email = request.getParameter("email");

        if (fullName == null || fullName.trim().isEmpty() || email == null || email.trim().isEmpty()) {
            request.setAttribute("error", "Họ tên và Email không được phép để trống!");
            request.setAttribute("employee", new Employee(empCode, fullName, email));
            request.setAttribute("actionPath", "update");
            request.setAttribute("title", "Sửa nhân viên");
            request.setAttribute("isEdit", true);
            request.getRequestDispatcher("/employee-form.jsp").forward(request, response);
        } else {
            Employee updatedEmp = new Employee(empCode, fullName.trim(), email.trim());
            employeeDAO.updateEmployee(updatedEmp);
            response.sendRedirect(request.getContextPath() + "/employees");
        }
    }

    private void processDelete(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        String empCode = request.getParameter("empCode");
        if (empCode != null && !empCode.trim().isEmpty()) {
            employeeDAO.deleteEmployee(empCode);
        }
        response.sendRedirect(request.getContextPath() + "/employees");
    }
}