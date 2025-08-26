package com.school.Student.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.school.Student.model.Student;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {

}
