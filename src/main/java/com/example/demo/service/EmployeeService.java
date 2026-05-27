package com.example.demo.service;

import com.example.demo.entity.Employee;
import com.example.demo.repository.EmployeeRepo;
import com.example.demo.response.EmployeeResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class EmployeeService {

    @Autowired
    private EmployeeRepo employeeRepo;

    // SAVE
    public Employee saveEmployee(Employee employee) {
        return employeeRepo.save(employee);
    }

    // GET ALL
    public List<EmployeeResponse> getAllEmployees() {

        List<Employee> employees = employeeRepo.findAll();

        List<EmployeeResponse> response = new ArrayList<>();

        for(Employee employee : employees) {

            response.add(
                    new EmployeeResponse(
                            employee.getId(),
                            employee.getName(),
                            employee.getEmail(),
                            employee.getAge(),
                            employee.getDepartment(),
                            employee.getSalary(),
                            employee.getStatus(),
                            employee.getJoiningDate()
                    )
            );
        }

        return response;
    }

    // GET BY ID
    public Employee getEmployeeById(int id) {
        return employeeRepo.findById(id).orElse(null);
    }

    // DELETE
    public String deleteEmployee(int id) {

        employeeRepo.deleteById(id);

        return "Employee Deleted Successfully";
    }

    // UPDATE
    public Employee updateEmployee(int id, Employee updatedEmployee) {

        Employee employee = employeeRepo.findById(id).orElse(null);

        if(employee != null) {

            employee.setName(updatedEmployee.getName());
            employee.setEmail(updatedEmployee.getEmail());
            employee.setAge(updatedEmployee.getAge());

            employee.setDepartment(updatedEmployee.getDepartment());
            employee.setSalary(updatedEmployee.getSalary());
            employee.setStatus(updatedEmployee.getStatus());
            employee.setJoiningDate(updatedEmployee.getJoiningDate());

            return employeeRepo.save(employee);
        }

        return null;
    }
}