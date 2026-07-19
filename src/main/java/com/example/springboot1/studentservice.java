package com.example.springboot1;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class studentservice {
    @Autowired
    studentRepo studentRepo;

    public List<student> getstudentdetails() {
        return studentRepo.findAll();

    }

    public student getstudentdetailsbyid(Long id ) {
        return studentRepo.findById(id).orElse(null);

    }

    public student insertdata(student student) {
        return studentRepo.save(student);

    }

    public student updatedata(Long id, student student1) {
        student r= studentRepo.findById(id).orElse(null);
        r.setName(student1.getName());
        r.setAge(student1.getAge());
        return studentRepo.save(r);

    }

    public String deletedata(Long id) {
        studentRepo.deleteById(id);
        return "data deleted successfully";

    }
}
