package com.raj_mohnani.demo.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.raj_mohnani.demo.model.Employee;

public interface EmployeeRepo extends JpaRepository<Employee,Long> {

    
}
