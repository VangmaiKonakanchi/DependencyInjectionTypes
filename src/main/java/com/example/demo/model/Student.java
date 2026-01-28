package com.example.demo.model;

import java.util.List;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import com.example.demo.service.Course;

@Component
public class Student {
	@Autowired
	Course c1;
	@Value("Keshri")
	String Name;
	@Value("138")
	int Sid;
	@Value("F")
	char gender;
	@Value("100.00")
	float marks;
	@Value("90.00")
	double avgmarks;
	@Value("TRUE")
	boolean active;
	@Value("#{'C-Lang,Java,Python'.split(',')}")
	List<String> FSubjects;
	public void display() {
		System.out.println("Student details are:");
		System.out.println("id:"+Sid);
		System.out.println("Name:"+Name);
		System.out.println("Gender:"+gender);
		System.out.println("Marks:"+marks);
		System.out.println("Average Marks:"+avgmarks);
		System.out.println("Activeness of Student:"+active);
		System.out.println("Intrested Subjects are:"+FSubjects);
		System.out.println("Course Names:"+c1.getCourseName());
	}
}
