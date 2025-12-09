package com.nt.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.nt.model.Student;

import jakarta.transaction.Transactional;

//@Repository
public interface StudentRepository extends JpaRepository<Student, Integer>{

	public List<Student> findBySname(String sname);
	
	//@Query("from Student where sid=:id")// both worked * not worked
	@Query("select s from Student s where s.sid=:id")
	public Student searchStudentById(@Param("id") int sid);
	
	@Query("update Student s set s.sname=:sname where s.sid=:id")
	@Transactional
	@Modifying
	
	public int updateStudentName(int id,String sname);
	
	@Query("select distinct s from Student s join s.course c")
	public List<Student> getStudentsWithCourses();


}
