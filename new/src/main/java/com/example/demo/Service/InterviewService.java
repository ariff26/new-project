package com.example.demo.Service;

import com.example.demo.Model.Interview;
import com.example.demo.Repository.QuesRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
@Service
public class InterviewService {
    @Autowired
    private QuesRepository quesRepository;

    public Interview createQues(Interview interview) {
        return quesRepository.save(interview);
    }


}
