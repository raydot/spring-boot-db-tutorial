package com.davekanter.first_postgres.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * An entity class represents a table in a database.
 */

 @NoArgsConstructor
 @AllArgsConstructor
 @Data
 @Entity
 @Table(name = "employee")

 public class Employee{
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Integer id;
  private String firstName;
  private String lastName;
  private Integer age;
  private String designation;
  private String phoneNumber;
  private LocalDate joinDate;
  private String address;
  private LocalDate dateOfBirth;
  private LocalDateTime createdAt;
  private LocalDateTime updatedAt;
 }

