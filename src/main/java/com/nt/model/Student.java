package com.nt.model;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import lombok.Data;

@Data
@Entity
public class Student {

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private Integer sid;
	private String sname;
	private String college;
	
	@OneToMany(cascade = CascadeType.ALL) 
	@JoinColumn(name="student_id") 
	private List<Course> course;
	
}
/*
  1.finder method=custom select operation
  select * from emp where sal>7500; findBy is fixed name then property name-> findBySname
  List<Student> findByStudentName(String name);--> correct it List<Student> findBySname(String name);
  2.@Query method= native sql quries for select opretions
  aggregate, join
  3.@Query+modifying = native sql quries for update operations
  --postman hit
  {
"sname":"Rahul",
"college":"MGM",
"course":[{
    "cname":"SQL"
},{
    "cname":"Python"
    }
]}
  
  
 */
