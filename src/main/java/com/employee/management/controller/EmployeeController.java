package com.employee.management.controller;
import java.util.List;
import org.springframework.web.bind.annotation.*;
import com.employee.management.entity.Employee;
import com.employee.management.service.EmployeeService;
@RestController @RequestMapping("/employees")
public class EmployeeController{
private final EmployeeService service;
public EmployeeController(EmployeeService service){this.service=service;}
@PostMapping public Employee add(@RequestBody Employee e){return service.save(e);}
@GetMapping public List<Employee> getAll(){return service.getAll();}
@DeleteMapping("/{id}") public void delete(@PathVariable Long id){service.delete(id);}
}