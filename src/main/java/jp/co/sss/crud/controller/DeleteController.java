package jp.co.sss.crud.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PathVariable;
import jp.co.sss.crud.bean.EmployeeBean;

@Controller
public class DeleteController {
    
    @GetMapping("/delete/{employeeId}")
    public String showDeleteConfirmation(@PathVariable("employeeId") Long employeeId, Model model) {
        EmployeeBean employee = // Fetch employee data by ID using a service
        model.addAttribute("employee", employee);
        return "delete-confirm";
    }

    @PostMapping("/delete/{employeeId}")
    public String processDelete(@PathVariable("employeeId") Long employeeId) {
        // Perform physical deletion of the employee data based on the ID
        // Call your service layer to delete the employee
        
        return "redirect:/delete/complete";
    }

    @GetMapping("/delete/complete")
    public String showDeleteComplete() {
        return "delete-complete";
    }
}
