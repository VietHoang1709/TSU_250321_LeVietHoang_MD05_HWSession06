package controller;

import model.Employee;
import service.EmployeeService;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;

import java.io.IOException;
import java.util.List;

@WebServlet(name = "EmployeeController", urlPatterns = {"/employees", "/employees/add"})
public class EmployeeController extends HttpServlet {
    private EmployeeService service = new EmployeeService();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String path = request.getServletPath();

        if ("/employees".equals(path)) {
            List<Employee> employees = service.getAllEmployees();
            request.setAttribute("employees", employees);
            request.getRequestDispatcher("/listEmployee.jsp").forward(request, response);
        } else if ("/employees/add".equals(path)) {
            request.getRequestDispatcher("/addEmployee.jsp").forward(request, response);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String position = request.getParameter("position");

        Employee employee = new Employee(name, email, position);
        service.addEmployee(employee);

        request.setAttribute("message", "Thêm nhân viên thành công!");
        response.sendRedirect("employees");
    }
}
