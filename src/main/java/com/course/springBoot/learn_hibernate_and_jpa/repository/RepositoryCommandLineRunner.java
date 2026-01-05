package com.course.springBoot.learn_hibernate_and_jpa.repository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class RepositoryCommandLineRunner implements CommandLineRunner {
	
	@Autowired
	private CourseRepository repository;
	
	@Autowired
	private StudentsRepository2 Studentrepository;
	
	@Override
	public void run(String... args) throws Exception {
		repository.insert();
		Studentrepository.insert();
	}

}
