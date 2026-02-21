package com.shariq.sm.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.shariq.sm.api.Student;
import com.shariq.sm.service.StudentService;

@Controller
public class StudentController {

	
	@Autowired
	private StudentService studentService;

	@GetMapping("/showStudent")
	public String showStudentList(Model model) {

		List<Student> studentList = studentService.loadStudents();
  
		model.addAttribute("students", studentList);

		return "student-list";
	}
	
	@GetMapping("/showAddStudentPage")
	public String addStudent(Model model) {
		
		Student student = new Student();
		
		model.addAttribute("student", student);


		return "add-student";
	}
	
	@PostMapping("/save-student")
	public String saveStudent(Student student) {
		
		System.out.println(student);
		
		//do a condition check
		//if the user doesn't have an id the do a insert
		//if the user does have an id --> do a update
		
		if(student.getId() == 0) {
			
			studentService.saveStudent(student);
		}
		
		else {
		
		studentService.update(student);
		}

		return "redirect:/showStudent";
	}
	
	@GetMapping("/updateStudent")
	public String updateStudent(@RequestParam("userID") int id,Model model) {
		
		Student theStudent = studentService.getStudent(id);
		System.out.println(theStudent);
		
		//setting the student information
		model.addAttribute("student",theStudent);
		
		return "add-student";
	}
	
	@GetMapping("/deleteStudent")
	public String deleteStudent(@RequestParam("userID") int id) {
		
		studentService.deleteStudent(id);
		
		
		return "redirect:/showStudent";

}
}
