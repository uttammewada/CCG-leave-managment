package com.api.interview.Employee;

import jakarta.websocket.server.PathParam;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/Employee")
public class EmployeeController {

    @Autowired
    EmployeeService service;

    @PostMapping
    public EmployeeModel createEmployee(@RequestBody EmployeeModel employeeModel){
        return service.saveEmployee(employeeModel);
    }

    @GetMapping
    public List<EmployeeModel> getAllEmployee(){
        return service.getAllEmployee();
    }

    @GetMapping("/{id}")
    public EmployeeModel getEmployee(@PathVariable Long id){
        return service.getById(id).orElse(null);
    }

    @PutMapping("/{id}")
    public EmployeeModel updateEmployee(@PathVariable Long id, @RequestBody EmployeeModel updateEmployee){
        return service.updateEmployee(id, updateEmployee);
    }
}
