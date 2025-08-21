package jp.co.sss.crud.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ModelAttribute;

import jp.co.sss.crud.bean.EmployeeBean;
import jp.co.sss.crud.service.EmployeeService;

@Controller
public class RegistrationController {

    @GetMapping("/registration")
    public String showRegistrationForm(Model model) {
        EmployeeBean employee = new EmployeeBean();
        // Set default values
        employee.setGender("Male");
        employee.setAuthority("Regular");

        model.addAttribute("employee", employee);
        return "registration-form";
    }

    @PostMapping("/registration")
    public String processRegistrationForm(@ModelAttribute("employee") EmployeeBean employee, Model model) {
        // Process the submitted employee data here
        // You can call your service to save the employee data

        model.addAttribute("employee", employee);
        return "registration-confirm";
    }

    @PostMapping("/registration/confirm")
    public String confirmRegistration(@ModelAttribute("employee") EmployeeBean employee) {
        // Additional processing if needed before confirming the registration
        return "registration-complete";
    }

    @GetMapping("/registration/confirm")
    public String returnToRegistrationForm(@ModelAttribute("employee") EmployeeBean employee) {
        return "registration-form";
    }
}
