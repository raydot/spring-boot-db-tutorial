package com.davekanter.first_postgres.controller;

import com.davekanter.first_postgres.entity.Employee;
import com.davekanter.first_postgres.service.EmployeeService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * The controller class is where all of the user requests are handled
 * and the required/appropriate responses are sent
 */

@RestController
@RequestMapping("/employee/v1")
@RequiredArgsConstructor
@Validated
public class EmployeeController {
  private final EmployeeService employeeService;

  /** 
   * This method is called when a GET request is made
   * URL: localhost:8080/employee/v1/
   * Purpose: Fetch all of the employees in the employee table
   * @return a list of employees 
   */
  @GetMapping("/")
  public ResponseEntity<List<Employee>> getAllEmployees() {
    return ResponseEntity.ok().body(employeeService.getAllEmployees());
  }

  /**
   * This method is called when a GET request is made
   * URL: localhost:8080/employee/v1/{id}
   * Purpose: Fetch and employee by their id
   * @param id
   * @return an employee object with the given id
   */
  @GetMapping("/{id}")
  public ResponseEntity<Employee> getEmployeeById(@PathVariable Integer id) {
    return ResponseEntity.ok().body(employeeService.getEmployeeById(id));
  }

  /**
   * This method is called when a POST request is made
   * URL: localhost:8080/employee/v1/
   * Purpose: save an employee entity
   * @param employee
   * @return Saved employee entity
   */
  @PostMapping("/")
  public ResponseEntity<Employee> saveEmployee(@RequestBody Employee employee) {
    // Autogenrate the ID, so don't set it
    employee.setId(null); // Ensure ID is null for new employees
    return ResponseEntity.ok().body(employeeService.saveEmployee(employee));
  }

  /**
   * This method is called when a PUT request is made
   * URL: localhost:8080/employee/v1/
   * Purpose: Update an employee entity
   * @param employee -- Employee object to be updated
   * @return Updated employee entity
   */
  @PutMapping("/")
  public ResponseEntity<Employee> updateEmployee(@RequestBody Employee employee) {
    return ResponseEntity.ok().body(employeeService.updateEmployee(employee));
  }

/**
 * This method is called when a DELETE request is made
 * URL: localhost:8080/employee/v1/{id}
 * Purpose: Delete an employee by their id
 * @param id -- id of the employee to be deleted
 * @return A string message indicating whether the delete was successful or not
 */

  @DeleteMapping("/{id}")
  public ResponseEntity<String> deleteEmployeeById(@PathVariable Integer id) {
    employeeService.deleteEmployeeById(id);
    return ResponseEntity.ok().body("Employee with id: " + id + " deleted successfully");
}


}

