package com.example.demo.controller;

import com.example.demo.service.InstructorDetailService;
import com.example.demo.service.InstructorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class MVCController {

    @Autowired
    private InstructorService instructorService;
    @Autowired
    private InstructorDetailService instructorDetailService;

    @GetMapping("/")
    public String getDashboard(Model model){
        model.addAttribute("instructors", instructorService.findAll());
        model.addAttribute("instructorDetails", instructorDetailService.findAll());
        return "dashboard";
    }
}
