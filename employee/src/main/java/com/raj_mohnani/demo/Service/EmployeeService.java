package com.raj_mohnani.demo.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.raj_mohnani.demo.Repository.EmployeeRepo;
import com.raj_mohnani.demo.model.Employee;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;

@Service
public class EmployeeService {

    private final EmployeeRepo repository;

    public EmployeeService(EmployeeRepo repository) {
        this.repository = repository;
    }

    // Add or save an employee
    public Employee saveEmployee(Employee employee) {
        return repository.save(employee);
    }

    // Retrieve all employees
    public List<Employee> getAllEmployees() {
        return repository.findAll();
    }

    // Retrieve employee by ID
    public Employee getEmployeeById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Employee not found with ID: " + id));
    }

    // Update an existing employee
    public Employee updateEmployee(Long id, Employee updatedEmployee) {
        Employee existing = getEmployeeById(id);
        existing.setName(updatedEmployee.getName());
        existing.setDepartment(updatedEmployee.getDepartment());
        return repository.save(existing);
    }

    // Delete employee by ID
    public void deleteEmployee(Long id) 
    {
        if (!repository.existsById(id)) 
        {
            throw new RuntimeException("Employee with ID " + id + " does not exist.");
        }
        repository.deleteById(id);
    }

    //delete all the employees in the employee table

    @PersistenceContext
    private EntityManager entityManager;

    @Transactional
    public void deleteAllEmployees()
     {
        entityManager.createNativeQuery("DELETE FROM employee").executeUpdate();
        entityManager.createNativeQuery("ALTER SEQUENCE employee_id_seq RESTART WITH 1").executeUpdate();
    }

}
