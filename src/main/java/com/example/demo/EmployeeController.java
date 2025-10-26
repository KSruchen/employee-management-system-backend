package com.example.demo;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/employees")
@CrossOrigin(origins = "http://localhost:5173")
public class EmployeeController {
    private final EmployeeRepository repo;

    public EmployeeController(EmployeeRepository repo) {
        this.repo = repo;
    }

    // Get all employees
    @GetMapping
    public List<Employee> getAll() {
        return repo.findAll();
    }

    // Create new employee
    @PostMapping
    public Employee create(@RequestBody Employee emp) {
        return repo.save(emp);
    }

    // Search by employee name (case-insensitive, contains)
    @GetMapping("/search")
    public List<Employee> search(@RequestParam String name) {
        return repo.findByEmpNameContainingIgnoreCase(name);
    }

    // Get one employee by ID (for edit/prefill form)
    @GetMapping("/{id}")
    public Employee getById(@PathVariable String id) {
        return repo.findById(id)
            .orElseThrow(() -> new RuntimeException("Employee not found: " + id));
    }

    // Update employee by ID (edit)
    @PutMapping("/{id}")
    public Employee updateEmployee(@PathVariable String id, @RequestBody Employee updatedEmp) {
        return repo.findById(id)
            .map(emp -> {
                emp.setEmpName(updatedEmp.getEmpName());
                emp.setAddress(updatedEmp.getAddress());
                emp.setPhone(updatedEmp.getPhone());
                emp.setAge(updatedEmp.getAge());
                emp.setGender(updatedEmp.getGender());
                emp.setRoleName(updatedEmp.getRoleName());
                emp.setRoleNumber(updatedEmp.getRoleNumber());
                emp.setFromDate(updatedEmp.getFromDate());
                emp.setToDate(updatedEmp.getToDate());
                emp.setNaFlag(updatedEmp.getNaFlag());
                emp.setDirectorate(updatedEmp.getDirectorate());
                emp.setDivision(updatedEmp.getDivision());
                // Add setEmail if email field exists
                return repo.save(emp);
            })
            .orElseThrow(() -> new RuntimeException("Employee not found: " + id));
    }

    // Delete employee by ID
    @DeleteMapping("/{id}")
    public void deleteEmployee(@PathVariable String id) {
        repo.deleteById(id);
    }
}
