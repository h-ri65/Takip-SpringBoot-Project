package com.TATA._STRIVE.TAKIP.Controller;

import com.TATA._STRIVE.TAKIP.Entity.Employee;
import com.TATA._STRIVE.TAKIP.Service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/employee")
public class EmployeeController {
    @Autowired
    private  EmployeeService service;


    @PreAuthorize("hasAnyRole('CEO','MANAGER')")
    @GetMapping
    public ResponseEntity<List<Employee>> getAll()
    {
        return ResponseEntity.ok(service.getAll());
    }


    @PreAuthorize("hasAnyRole('CEO','MANAGER')")
    @GetMapping("/{empId}")
    public ResponseEntity<Employee> getId(@PathVariable Integer empId)
    {
        return ResponseEntity.ok(service.getId(empId));
    }


    @PreAuthorize("hasAnyRole('CEO','MANAGER')")
    @PostMapping
    public ResponseEntity<Employee> insert(@RequestBody Employee employee)
    {
        return ResponseEntity.ok(service.insert(employee));
    }


    @PreAuthorize("hasAnyRole('CEO','MANAGER')")
    @PutMapping("/{empId}")
    public ResponseEntity<Employee> update(@PathVariable Integer empId, @RequestBody Employee employee)
    {
       return ResponseEntity.ok(service.update(empId,employee));
    }


    @PreAuthorize("hasAnyRole('CEO','MANAGER')")
    @DeleteMapping("/{empId}")
    public  ResponseEntity<Employee>delete(@PathVariable Integer empId)
    {
        return ResponseEntity.ok(service.delete(empId));
    }
}
