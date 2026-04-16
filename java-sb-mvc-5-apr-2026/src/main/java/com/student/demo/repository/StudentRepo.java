package com.student.demo.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.student.demo.entities.Student;
@Repository
public interface StudentRepo extends JpaRepository<Student, Integer> {

@Query("select s from Student s where s.email=:e and s.password=:p")
public Optional<Student> checkLogin(String e, String p);
}