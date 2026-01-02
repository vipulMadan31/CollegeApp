package com.example.demo;

import com.example.demo.service.InstructorService;
import jakarta.transaction.Transactional;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class CollegeAppApplicationTests {

	@Autowired
	private InstructorService instructorService;
	@Test
	void contextLoads() {

	}

	@Test
	@Transactional
	void seeIt(){
		System.out.println(instructorService.findById(1).getEmail());
	}

}
