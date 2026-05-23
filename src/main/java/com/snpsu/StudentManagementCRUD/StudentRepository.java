package com.snpsu.StudentManagementCRUD;

import org.springframework.data.jpa.repository.JpaRepository;
//JPA helps to connect to the database & perform operations
//It helps with lots of built-in method that are used for CRUD OPERATIONS
public interface StudentRepository extends JpaRepository<Student, Long> {
}
