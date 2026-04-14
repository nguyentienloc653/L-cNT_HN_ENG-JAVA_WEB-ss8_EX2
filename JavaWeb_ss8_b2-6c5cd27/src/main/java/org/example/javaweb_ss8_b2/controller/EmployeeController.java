package org.example.javaweb_ss8_b2.controller;

import org.example.javaweb_ss8_b2.dto.EmployeeDto;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class EmployeeController {

    @GetMapping("/bai2")
    public String showForm(Model model) {
        model.addAttribute("employee", new EmployeeDto());
        return "bai2";
    }

    @PostMapping("/bai2/add-employee")
    public String saveEmployee(
            @Valid @ModelAttribute("employee") EmployeeDto employee,
            BindingResult bindingResult,
            Model model) {

        if (bindingResult.hasErrors()) {
            return "bai2";
        }

        return "redirect:/bai2/success";
    }

    @GetMapping("/bai2/success")
    public String success() {
        return "success";
    }
}
