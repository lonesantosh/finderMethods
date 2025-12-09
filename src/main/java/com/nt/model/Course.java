package com.nt.model;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.Data;

@Entity
@Data
public class Course {

	@Id
	@GeneratedValue
	private Integer cid;
	private String cname;
	
	@ManyToOne
	 @JoinColumn(name = "student_id") 
	@JsonIgnore
	private Student student;
}
