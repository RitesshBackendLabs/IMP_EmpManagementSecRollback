package com.employee.management.service;
import java.util.List;
import org.springframework.stereotype.Service;
import com.employee.management.entity.Employee;
import com.employee.management.repository.EmployeeRepository;
@Service
public class EmployeeService{
private final EmployeeRepository repo;
public EmployeeService(EmployeeRepository repo){this.repo=repo;}
public Employee save(Employee e){return repo.save(e);}
public List<Employee> getAll(){return repo.findAll();}
public void delete(Long id){repo.deleteById(id);}
}