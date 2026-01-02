package com.example.demo.service;

import com.example.demo.entity.InstructorDetail;
import com.example.demo.repository.InstructorDetailRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class InstructorDetailService {

    private InstructorDetailRepository InstructorDetailRepository;

    public InstructorDetailService(InstructorDetailRepository InstructorDetailRepository) {
        this.InstructorDetailRepository = InstructorDetailRepository;
    }

    public List<InstructorDetail> findAll() {
        return InstructorDetailRepository.findAll();
    }

    public InstructorDetail findById(Integer id) {
        return InstructorDetailRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("InstructorDetail not found: " + id));
    }

    public void save(InstructorDetail InstructorDetail) {
        InstructorDetailRepository.save(InstructorDetail);
    }

    public void deleteById(Integer id) {
        InstructorDetailRepository.deleteById(id);
    }
}
