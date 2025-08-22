package com.TATA._STRIVE.TAKIP.Repository;

import com.TATA._STRIVE.TAKIP.Entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeRepository extends JpaRepository<Employee,Integer> {
}
