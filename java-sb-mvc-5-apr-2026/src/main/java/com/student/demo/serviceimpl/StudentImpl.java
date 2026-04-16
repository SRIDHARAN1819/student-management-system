package com.student.demo.serviceimpl;

 
	import java.util.ArrayList;
	import java.util.List;

	import org.springframework.beans.factory.annotation.Autowired;
	import org.springframework.stereotype.Service;

	import com.student.demo.dto.StudentDto;
	import com.student.demo.dto.UserDto;
	import com.student.demo.entities.Student;
	import com.student.demo.repository.StudentRepo;
	import com.student.demo.service.StudentService;

	@Service
	public class StudentImpl implements StudentService{
	@Autowired
	StudentRepo studentRepo;

	@Override
	public StudentDto insertStudent(StudentDto studentDto) {

	Student s = new Student();

	// s.setRoll(studentDto.getRoll());
	s.setName(studentDto.getName());
	s.setEmail(studentDto.getEmail());
	s.setPassword(studentDto.getPassword());

	Student resStudent= studentRepo.save(s);

	StudentDto sdto = new StudentDto();
	sdto.setRoll(resStudent.getRoll());
	sdto.setName(resStudent.getName());
	sdto.setEmail(resStudent.getEmail());
	sdto.setPassword(resStudent.getPassword());

	return sdto;
	}

	@Override
	public List<StudentDto> getAllStudents() {


	List<Student> allStu= studentRepo.findAll();

	List<StudentDto> allStuDto = new ArrayList();

	for( Student s : allStu)
	{
	StudentDto sdto= new StudentDto();

	sdto.setRoll(s.getRoll());
	sdto.setName(s.getName());
	sdto.setEmail(s.getEmail());
	sdto.setPassword(s.getPassword());

	allStuDto.add(sdto);
	}

	return allStuDto;
	}

	@Override
	public StudentDto getStuByRoll(int roll) throws Exception {

	Student stu= studentRepo.findById(roll).orElseThrow(()-> new Exception("the roll not found: "+ roll));

	StudentDto sdto = new StudentDto();
	sdto.setRoll(stu.getRoll());
	sdto.setName(stu.getName());
	sdto.setEmail(stu.getEmail());
	sdto.setPassword(stu.getPassword());

	return sdto;
	}

	@Override
	public StudentDto updateStudent(StudentDto studentDto) {

	Student oldStu= studentRepo.findById(studentDto.getRoll()).get();

	if(studentDto.getName()==null)
	{
	studentDto.setName(oldStu.getName());
	}
	if(studentDto.getEmail()==null)
	{
	studentDto.setEmail(oldStu.getEmail());
	}
	if(studentDto.getPassword()==null)
	{
	studentDto.setPassword(oldStu.getPassword());
	}

	  Student s = new Student();
	 
	s.setRoll(studentDto.getRoll());
	s.setName(studentDto.getName());
	s.setEmail(studentDto.getEmail());
	s.setPassword(studentDto.getPassword());

	  Student resStudent= studentRepo.save(s);
	 
	// StudentDto sdto = new StudentDto();
	// sdto.setRoll(resStudent.getRoll());
	// sdto.setName(resStudent.getName());
	// sdto.setEmail(resStudent.getEmail());
	// sdto.setPassword(resStudent.getPassword());
	//
	return studentDto;
	}

	@Override
	public void delStudentById(int roll) {

	studentRepo.deleteById(roll);

	}

	@Override
	public void login(UserDto userDto) throws Exception {


	studentRepo.checkLogin(userDto.getEmail(),userDto.getPassword()).orElseThrow(()->new Exception("no user found") );
	}
}