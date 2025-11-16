package net.javaguides.sms;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import net.javaguides.sms.entity.Student;
import net.javaguides.sms.repository.StudentRepository;

@SpringBootApplication
public class SchoolManagementSystemApplication implements CommandLineRunner { // CommandLineRunner is used to run some
																				// code automatically when the Spring
																				// Boot application starts.

	public static void main(String[] args) {
		SpringApplication.run(SchoolManagementSystemApplication.class, args);
	}

	@Autowired
	private StudentRepository studentRepository;
	
	@Override
	public void run(String... args) throws Exception {
		
//		Student std1 = new Student("Kedar","Swami","my@gmail.com");
//		studentRepository.save(std1);
//
//		Student std2 = new Student("Yash","Gaikwad","yash@gmail.com");
//		studentRepository.save(std2);
	}

}
