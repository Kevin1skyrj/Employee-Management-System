package com.conicent.ems.web.mvc;

import com.conicent.ems.model.Employee;
import com.conicent.ems.service.EmployeeService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/employees")
public class EmployeeController {

    private final EmployeeService service;

    public EmployeeController(EmployeeService service) {
        this.service = service;
    }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("employees", service.findAll());
        return "employees/list";
    }

    @GetMapping("/new")
    public String createForm(Model model) {
        model.addAttribute("employee", new Employee());
        return "employees/form";
    }

    @PostMapping
    public String create(@Valid @ModelAttribute("employee") Employee employee, 
                        BindingResult result, 
                        RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) return "employees/form";
        
        try {
            service.create(employee);
            redirectAttributes.addFlashAttribute("successMessage", 
                "Employee '" + employee.getFirstName() + " " + employee.getLastName() + "' has been added successfully!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", 
                "Failed to add employee. " + (e.getMessage().contains("email") ? "Email already exists." : "Please try again."));
        }
        return "redirect:/employees";
    }

    @GetMapping("/{id}/edit")
    public String editForm(@PathVariable Long id, Model model, RedirectAttributes redirectAttributes) {
        try {
            model.addAttribute("employee", service.findById(id));
            return "employees/form";
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", "Employee not found.");
            return "redirect:/employees";
        }
    }

    @PostMapping("/{id}")
    public String update(@PathVariable Long id, 
                        @Valid @ModelAttribute("employee") Employee employee, 
                        BindingResult result, 
                        RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) return "employees/form";
        
        try {
            service.update(id, employee);
            redirectAttributes.addFlashAttribute("successMessage", 
                "Employee '" + employee.getFirstName() + " " + employee.getLastName() + "' has been updated successfully!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", 
                "Failed to update employee. " + (e.getMessage().contains("email") ? "Email already exists." : "Please try again."));
        }
        return "redirect:/employees";
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            Employee employee = service.findById(id);
            String employeeName = employee.getFirstName() + " " + employee.getLastName();
            service.delete(id);
            redirectAttributes.addFlashAttribute("successMessage", 
                "Employee '" + employeeName + "' has been deleted successfully!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", "Failed to delete employee. Please try again.");
        }
        return "redirect:/employees";
    }
}
