package com.timposulabs.belajar.dao;

import com.timposulabs.belajar.entity.Student;

public interface StudentDAO {

	void save(Student student);
	Student findById(Long id);
}
