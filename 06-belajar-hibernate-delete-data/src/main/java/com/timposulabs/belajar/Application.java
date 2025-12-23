package com.timposulabs.belajar;

import java.util.List;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import com.timposulabs.belajar.dao.StudentDAO;
import com.timposulabs.belajar.entity.Student;

@SpringBootApplication
public class Application {

    public static void main(String[] args) {
		SpringApplication.run(Application.class, args);
	}

	// Method ini akan mencetak di command line
	@Bean
	public CommandLineRunner commandLineRunner(StudentDAO studentDAO) {
		return runner -> {

//			createStudent(studentDAO);

//			createMultipleStudent(studentDAO);
			
//			readStudent(studentDAO);
			
//			findAllQuery(studentDAO);
		
//			findStudentByLastName(studentDAO);
		
//			updateStudent(studentDAO);
		
			deleteStudent(studentDAO);
		};
	}

	private void createStudent(StudentDAO studentDAO) {
		System.out.println("Creating Student...");
		Student student = new Student(null, "Ucup", "Topekox", "ucup@gmail.com");
		studentDAO.save(student);
		System.out.println("Saved student.. with id " + student.getId());
	}

	private void createMultipleStudent(StudentDAO studentDAO) {
		System.out.println("Creating Student...");
		Student student1 = new Student(null, "Ade", "Agustian", "adep@gmail.com");
		Student student2 = new Student(null, "Azwar", "Anas", "azwar@gmail.com");
		Student student3 = new Student(null, "Abdul", "Munir", "munir@gmail.com");
		Student student4 = new Student(null, "Made", "Cantika", "cantika@gmail.com");

		studentDAO.save(student1);
		studentDAO.save(student2);
		studentDAO.save(student3);
		studentDAO.save(student4);

		System.out.println("Saved multiple student.. "
				+ List.of(student1.toString(), student2.toString(), student3.toString(), student4).toString());
	}
	
	private void readStudent(StudentDAO studentDAO) {
		// create student
		System.out.println("Create Student");
		Student student = new Student(null, "Inaya", "Rusli", "inay@gmail.com");
		
		// save student
		System.out.println("Save Student");
		studentDAO.save(student);
		
		// display id
		Long id = student.getId();
		System.out.println("Student saved with id = " + id);
		
		// load id form database
		System.out.println("Search student form database with id: " + id);
		Student studentSearch = studentDAO.findById(id);
		
		// display student
		System.out.println("Found student: " + studentSearch.toString());
	}
	
	private void findAllQuery(StudentDAO studentDAO) {
		List<Student> studentList = studentDAO.findAll();
		
		for (var student : studentList) {
			System.out.println(student);
		}
	}

	private void findStudentByLastName(StudentDAO studentDAO) {
		List<Student> studentList = studentDAO.findByLastName("Topekox");
		
		for (var student : studentList) {
			System.out.println(student);
		}		
	}
	
	private void updateStudent(StudentDAO studentDAO) {
		Long id = 9L;
		System.out.println("Get student with id = " + id);
		Student student = studentDAO.findById(id);	
		
		System.out.println("Update Student...");
		student.setEmail("aco@gmail.com");
		
		studentDAO.update(student);
		System.out.println("Updated student= " + student);
	}
	
	private void deleteStudent(StudentDAO studentDAO) {
		Long id = 8L;
		System.out.println("Delete Student with id: " + id);
		studentDAO.delete(id);
	}
}
