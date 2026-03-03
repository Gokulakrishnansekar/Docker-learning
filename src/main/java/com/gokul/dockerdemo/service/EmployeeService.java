package com.gokul.dockerdemo.service;

import com.gokul.dockerdemo.model.Employee;
import com.gokul.dockerdemo.repository.EmployeeRepository;
import lombok.NoArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeService {
    private final EmployeeRepository employeeRepository;
    public EmployeeService(EmployeeRepository employeeRepository){
        this.employeeRepository=employeeRepository;
    }

    public List<Employee> finalAll()
    {
      return  employeeRepository.findAll();
    }
    public Employee addEmployee(Employee employee)
    {
        return  employeeRepository.save(employee);
    }



}
