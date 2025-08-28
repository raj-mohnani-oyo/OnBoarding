package com.raj_mohnani.demo.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.raj_mohnani.demo.Service.EmployeeService;
import com.raj_mohnani.demo.model.Employee;

@RestController
public class EmployeeController {
    @Autowired
    private EmployeeService service;

    @RequestMapping(value="/api/employees",method=RequestMethod.GET)
    public List<Employee> getAllEmployees()
    {
        return service.getAllEmployees();
    }
    @RequestMapping(value="/api/employees/{id}",method=RequestMethod.GET)
    public Employee getEmployeeById(@PathVariable Long id)
    {
        return service.getEmployeeById(id);
    }

    @RequestMapping(value="/api/employees",method=RequestMethod.POST)
    public void createEmployee(@RequestBody Employee employee)
    {
        service.saveEmployee(employee);
    }

    @RequestMapping(value="/api/employees/{id}",method=RequestMethod.PUT)
    public void updatedEmployee(@PathVariable Long id,@RequestBody Employee employee )
    {
        service.updateEmployee(id, employee);
    }

    @RequestMapping(value = "/api/employees/{id}",method=RequestMethod.DELETE)
    public void deleteEmployee(@PathVariable Long id)
    {
        service.deleteEmployee(id);
    }
    @RequestMapping(value="/api/employees", method=RequestMethod.DELETE)
    public void deleteAll() {
        service.deleteAllEmployees();
    }
    

}
