package com.TATA._STRIVE.TAKIP.Service;

import com.TATA._STRIVE.TAKIP.Entity.Employee;
import com.TATA._STRIVE.TAKIP.Repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class EmployeeService {
    @Autowired
    private  EmployeeRepository employeeRepository;



    public List<Employee> getAll()
    {
        return employeeRepository.findAll();
    }

    public Employee getId(Integer empId)
    {
        return employeeRepository.findById(empId).orElse(null);
    }



    public Employee update(Integer empId, Employee employee)
    {
        Employee employee1 = employeeRepository.findById(empId)
                .orElseThrow(() -> new RuntimeException("Employee not found with ID: " + empId));
        employee1.setName(employee.getName());
        employee1.setEmail(employee.getEmail());
        employee1.setPosition(employee.getPosition());
        return employeeRepository.save(employee1);
    }
    public Employee delete(Integer empId)
    {
        Employee employee=employeeRepository.findById(empId).orElse(null);
        if(employee!=null)
        {
            employeeRepository.delete(employee);
        }
        return employee;
    }

    public Employee insert(Employee employee)
    {
        return employeeRepository.save(employee);
    }
}

