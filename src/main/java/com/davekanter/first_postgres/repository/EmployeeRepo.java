package com.davekanter.first_postgres.repository;

import com.davekanter.first_postgres.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Repository is an interface that provides access to data in a database
 */

 public interface EmployeeRepo extends JpaRepository<Employee, Integer>{

 }