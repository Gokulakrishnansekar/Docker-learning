package com.gokul.dockerdemo.controller;

import com.gokul.dockerdemo.model.Employee;
import com.gokul.dockerdemo.service.EmployeeService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

@Slf4j
@RestController

public class EmployeeController {
    private final EmployeeService employeeService;
    public EmployeeController(EmployeeService employeeService){
        this.employeeService=employeeService;
    }

    @RequestMapping("/employees")
    public List<Employee> getAllEmployees(){
        return  employeeService.finalAll();
    }


    @GetMapping("/addEmployee")
    public Employee addedEmployee()
    {
        Employee e=new Employee();
        e.setAge(10);
        e.setName("abi_new");
      return  this.employeeService.addEmployee(e);

    }

}
