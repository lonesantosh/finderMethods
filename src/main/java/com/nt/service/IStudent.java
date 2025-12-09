package com.nt.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.nt.model.Student;


public interface IStudent {

	public String addStudent(Student st);
	public List<Student> findAll();
}
