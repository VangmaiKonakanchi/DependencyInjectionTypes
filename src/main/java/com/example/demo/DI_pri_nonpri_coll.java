package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.example.demo.model.Student;
@SpringBootApplication
public class DI_pri_nonpri_coll implements CommandLineRunner
{
	@Autowired
	Student s1;
	
	@Override
	public void run(String... args) throws Exception
	{
		s1.display();
		
	}
	
	

}
