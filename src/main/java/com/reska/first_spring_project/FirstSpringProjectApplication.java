package com.reska.first_spring_project;

import java.util.List;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import com.reska.first_spring_project.model.Student;
import com.reska.first_spring_project.service.StudentService;

@SpringBootApplication
public class FirstSpringProjectApplication {

	public static void main(String[] args) {
		ApplicationContext context =SpringApplication.run(FirstSpringProjectApplication.class, args);
		Student s = context.getBean(Student.class);

		s.setRollNo(104);
		s.setName("reska");
		s.setMarks(86);

		//System.out.println("fasvsavav 1213 1615");
		//System.out.println(s.toString());

		StudentService service = context.getBean(StudentService.class);
		service.addStudent(s);
		
		System.out.println("--- Veritabanındaki Tüm Öğrenciler ---");
		List<Student> students = service.getStudents();
		for (Student student : students) {
			System.out.println(student);
		}
	}

}