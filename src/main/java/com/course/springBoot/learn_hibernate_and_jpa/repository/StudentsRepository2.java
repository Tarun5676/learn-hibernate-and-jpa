package com.course.springBoot.learn_hibernate_and_jpa.repository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class StudentsRepository2 {
	
	@Autowired
	private JdbcTemplate springjdbctemplate;
	
	private static String INSERT_QUERY="""
			insert into Students(id,name,branch) values(1,'Tarun','CSE');
			""";
	
	public void insert() {
		springjdbctemplate.update(INSERT_QUERY);
	}
	

}
