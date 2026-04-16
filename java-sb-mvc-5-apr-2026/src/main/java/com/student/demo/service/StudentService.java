package com.student.demo.service;
 
	import java.util.List;

	import com.student.demo.dto.StudentDto;
	import com.student.demo.dto.UserDto;
	 

	public interface StudentService {

	public StudentDto insertStudent(StudentDto studentDto);
	public List<StudentDto> getAllStudents();
	public StudentDto getStuByRoll(int roll)throws Exception ;
	public StudentDto updateStudent(StudentDto studentDto);
	public void delStudentById(int roll);

	public void login(UserDto userDto)throws Exception;

}
