package jp.co.sss.crud.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import jp.co.sss.crud.bean.EmployeeBean;
import jp.co.sss.crud.service.EmployeeService;

import java.util.List;

@Controller
@RequestMapping("/employee")
public class EmployeeController {

    @Autowired
    private EmployeeService employeeService; // Autowire the EmployeeService

    @GetMapping("/list")
    public String getAllEmployees(Model model) {
        List<EmployeeBean> employees = employeeService.getAllEmployeesData(); // Retrieve all employees with necessary data

        model.addAttribute("employees", employees); // Add employee list to the model for displaying in the view

        return "employee-list"; // Return the view name where employee information will be displayed
    }
}
