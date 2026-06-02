package com.ciel.studentportal.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.ciel.studentportal.entity.Student;

public interface StudentRepository extends JpaRepository<Student, Long> {
}