package com.example.demo.Controller;

import org.springframework.web.bind.annotation.*;

@RestController
public class EmployeeController {

    @GetMapping("/employees")
    public String getAllEmployees() {
        return "Displaying all employees";
    }

    @GetMapping("/employees/{id}")
    public String getEmployeeById(@PathVariable int id) {
        return "Employee ID: " + id;
    }

    @PostMapping("/employees")
    public String addEmployee(@RequestBody String employee) {
        return "Employee added successfully: " + employee;
    }

    @PutMapping("/employees/{id}")
    public String updateEmployeeSalary(@PathVariable int id, @RequestBody String salary) {
        return "Employee " + id + " salary updated successfully: " + salary;
    }

    @DeleteMapping("/employees/{id}")
    public String deleteEmployee(@PathVariable int id) {
        return "Employee " + id + " deleted successfully";
    }

}