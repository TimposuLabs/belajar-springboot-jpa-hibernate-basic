package com.timposulabs.belajar.dao;

import java.util.List;

import com.timposulabs.belajar.entity.Student;

public interface StudentDAO {

	void save(Student student);
	
	Student findById(Long id);
	
	List<Student> findAll();
	
	List<Student> findByLastName(String lastName);

	void update(Student student);
	
	void delete(Long id);
}
