package com.example.demo.Controller;
import com.example.demo.Repository.DevsRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DevsController {

    @Autowired
    private DevsRepo devsRepo;

//    @PostMapping("/developer")
//    public String developer(@RequestBody Developer developer) {
//        devsRepo.save(developer);
//        return "success";
//    }

    @PostMapping("/developer")
    public Developer add(@RequestBody Developer developer){
        devsRepo.save(developer);
        return developer;
    }
}
