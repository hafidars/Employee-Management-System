package com.emplolyeeMangementSystem.controller;

import com.emplolyeeMangementSystem.entity.Employee;
import com.emplolyeeMangementSystem.entity.Shift;
import com.emplolyeeMangementSystem.repository.EmployeeRepository;
import com.emplolyeeMangementSystem.repository.ShiftRepository;
import com.emplolyeeMangementSystem.service.EmployeeService;
import com.emplolyeeMangementSystem.service.ShiftService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class ShiftController {
    
    @Autowired
    private ShiftService shiftService;

    @Autowired
    private EmployeeService employeeService;

    @Autowired
    private EmployeeRepository employeeRepository;  // Inject EmployeeRepository

    @Autowired
    private ShiftRepository shiftRepository;  // Inject ShiftRepository

    @GetMapping("/shifts")
    public String showShifts(Model model) {
        model.addAttribute("shifts", shiftService.getAllShifts());
        model.addAttribute("employees", employeeService.getAllEmployee());
        return "shifts";
    }

    @PostMapping("/shifts")
    public String addShift(@Validated @ModelAttribute Shift shift, BindingResult result, @RequestParam Integer employee) {
        if (result.hasErrors()) {
            return "shifts"; // Return to the shift page if validation fails
        }

        // Convert employee ID into Employee object
        Employee employeeEntity = employeeRepository.findById(employee)
                                                    .orElseThrow(() -> new IllegalArgumentException("Invalid employee ID"));

        // Set the employee for the shift
        shift.setEmployee(employeeEntity);

        // Save the shift
        shiftRepository.save(shift);

        return "redirect:/shifts"; // Redirect after successful submission
    }
   
    @PostMapping("/shifts/delete")
    public String deleteShift(@RequestParam Integer shiftId) {
        shiftService.deleteShift(shiftId);
        return "redirect:/shifts";
    }


}
