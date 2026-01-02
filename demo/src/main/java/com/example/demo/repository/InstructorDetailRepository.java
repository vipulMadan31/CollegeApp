package com.example.demo.repository;

import com.example.demo.entity.Instructor;
import com.example.demo.entity.InstructorDetail;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InstructorDetailRepository extends JpaRepository<InstructorDetail, Integer> {

}
