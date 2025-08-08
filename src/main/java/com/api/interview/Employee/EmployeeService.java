package com.api.interview.Employee;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EmployeeService {

    @Autowired
    EmployeeRepo repo;
    public EmployeeModel saveEmployee(EmployeeModel employeeModel) {
        return repo.save(employeeModel);
    }

    public List<EmployeeModel> getAllEmployee() {
        return repo.findAll();
    }

    public Optional<EmployeeModel> getById(Long id) {
        return repo.findById(id);
    }

    public EmployeeModel updateEmployee(Long id, EmployeeModel updateEmployee) {
        EmployeeModel existing = repo.findById(id).orElse(null);
        if(existing != null){
            existing.setName(updateEmployee.getName());
            existing.setDepartment(updateEmployee.getDepartment());
            existing.setSalary(updateEmployee.getSalary());
            return repo.save(existing);
        }else{
            return null;
        }

    }
}
