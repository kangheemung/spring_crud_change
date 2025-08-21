package jp.co.sss.crud.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import jp.co.sss.crud.bean.EmployeeBean;

@Controller
public class UpdateController {

    @GetMapping("/update/{employeeId}")
    public String showUpdateForm(@PathVariable("employeeId") Long employeeId, Model model) {
        EmployeeBean employee = // Fetch employee data by ID using a service
        model.addAttribute("employee", employee);
        return "update-form";
    }

    @PostMapping("/update")
    public String processUpdateForm(@ModelAttribute("employee") EmployeeBean employee, Model model) {
        // Process the submitted update data here
        // You can call your service to update the employee data
        
        model.addAttribute("employee", employee);
        return "update-confirm";
    }

    @PostMapping("/update/confirm")
    public String confirmUpdate(@ModelAttribute("employee") EmployeeBean employee) {
        // Additional processing if needed before confirming the update
        return "update-complete";
    }

    @GetMapping("/update/confirm")
    public String returnToUpdateForm(@ModelAttribute("employee") EmployeeBean employee) {
        return "update-form";
    }
}
