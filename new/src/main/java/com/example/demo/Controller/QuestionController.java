package com.example.demo.Controller;


import com.example.demo.Model.Interview;

import com.example.demo.Repository.QuesRepository;



import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/interview")
public class QuestionController {
    @Autowired
    QuesRepository quesRepository;




    @PostMapping("/testing")
    public String testing(@RequestBody Interview interview) {
        quesRepository.save(interview);
        return "testing";
    }










}
