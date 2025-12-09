package com.nt.service;

import java.util.List;

import org.hibernate.annotations.Comment;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import com.nt.model.Student;
import com.nt.repo.StudentRepository;

@Component
public class StudentServiceImpl implements IStudent{

	
	@Autowired
	private StudentRepository repo;
	
	@Override
	public String addStudent(Student st) {
		int id=repo.save(st).getSid();
		return "Student saved with id "+id;
	}
	
	@Override
	public List<Student> findAll() {
		List<Student> all=repo.findAll();
		return all;
	}
}
