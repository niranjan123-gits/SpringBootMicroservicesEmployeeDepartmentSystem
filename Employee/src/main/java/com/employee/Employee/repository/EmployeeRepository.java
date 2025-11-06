package com.employee.Employee.repository;

import com.employee.Employee.model.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface EmployeeRepository  extends JpaRepository<Employee,Long> {

    //   Optional<Employee>findEmail(String email);
}
