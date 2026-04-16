package com.student.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.student.demo.dto.LoginRes;
import com.student.demo.dto.ResourceNotFound;
import com.student.demo.dto.StudentDto;
import com.student.demo.dto.UserDto;
import com.student.demo.repository.StudentRepo;
import com.student.demo.service.StudentService;

@RestController
@RequestMapping("/students")
@CrossOrigin(origins = "http://127.0.0.1:5500/")
public class StudentController {

    private StudentRepo studentRepo;
    @Autowired
    StudentService studentService;

    StudentController(StudentRepo studentRepo) {
        this.studentRepo = studentRepo;
    }

    @PostMapping("/addstu")
    public ResponseEntity<StudentDto> addStudent(@RequestBody StudentDto studentDto) {
        StudentDto stuRes = studentService.insertStudent(studentDto);
        return new ResponseEntity<StudentDto>(stuRes, HttpStatus.CREATED);
    }

    @GetMapping("/allstu")
    public ResponseEntity<List<StudentDto>> fetchAllStu() {
        List<StudentDto> allRes = studentService.getAllStudents();

        return new ResponseEntity<List<StudentDto>>(allRes, HttpStatus.OK);
    }

    @GetMapping("/id/{roll}")
    public ResponseEntity<?> fetchStuByRoll(@PathVariable int roll) {

        try {
            StudentDto stuDto = studentService.getStuByRoll(roll);
            return new ResponseEntity<StudentDto>(stuDto, HttpStatus.OK);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(new ResourceNotFound(e.getMessage()));
        }
    }

    @PutMapping("/stuupdate")
    public ResponseEntity<StudentDto> editStudent(@RequestBody StudentDto studentDto) {
        StudentDto sdto = studentService.updateStudent(studentDto);

        return new ResponseEntity<StudentDto>(sdto, HttpStatus.OK);

    }

    @DeleteMapping("studel/id/{roll}")
    public ResponseEntity<Void> delStuByRoll(@PathVariable int roll) {
        studentService.delStudentById(roll);

        return new ResponseEntity<Void>(HttpStatus.OK);
    }

    @PostMapping("/login")
    public ResponseEntity<?> loginUser(@RequestBody UserDto userDto) {
        try {
            studentService.login(userDto);
            return ResponseEntity.ok(new LoginRes("User  Success"));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(new LoginRes(e.getMessage()));
        }

    }

}
