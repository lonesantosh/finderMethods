package com.nt.rest;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.nt.model.Student;
import com.nt.repo.StudentRepository;
import com.nt.service.IStudent;

@RestController
@RequestMapping("/std")
public class StudentController {

	@Autowired
	private IStudent service;

	@Autowired
	private StudentRepository repo1;

	@GetMapping("/withCource")
	public List<Student> getStudentsWithCourses() {
	    return repo1.getStudentsWithCourses();
	}
	@PostMapping("/add")
	public String addStudent(@RequestBody Student st) {
		String res = service.addStudent(st);
		return res;
	}

	@GetMapping("data/{name}") // localhost:4041/std/data/Ravi
	public List<Student> getStudentByNames(@PathVariable("name") String sname) {

		List<Student> list = repo1.findBySname(sname);
		return list;
	}

	// public List<Student> getStudentByNames(@RequestParam("sname") String sname){
//		
//		List<Student> list=repo1.findBySname(sname);
//		return list;
//	}

	@GetMapping("/all")
	public List<Student> allStudentData() {
		return service.findAll();
	}

	@GetMapping("/search/{id}")//localhost:4041/std/search/1
	public Student getStudentByid(@PathVariable int id) {
		Student ss = repo1.searchStudentById(id);
		return ss;
	}
	
	@PutMapping("/update/{id}/{sname}")//localhost:4041/std/update/1/Atish
	public int updateStudent(@PathVariable("id") int sid, @PathVariable("sname") String sname) {
		
		int res= repo1.updateStudentName(sid,sname);
		return res;
	}

}
