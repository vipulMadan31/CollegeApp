package com.example.demo.service;

import com.example.demo.entity.Instructor;
import com.example.demo.repository.InstructorRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class InstructorService {

    private InstructorRepository InstructorRepository;
    
    public InstructorService(InstructorRepository InstructorRepository) {
        this.InstructorRepository = InstructorRepository;
    }

    public List<Instructor> findAll() {
        return InstructorRepository.findAll();
    }

    public Instructor findById(Integer id) {
        return InstructorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Instructor not found: " + id));
    }

    public void save(Instructor Instructor) {
        InstructorRepository.save(Instructor);
    }

    public void deleteById(Integer id) {
        InstructorRepository.deleteById(id);
    }
}
