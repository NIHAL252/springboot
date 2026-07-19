package com.example.springboot1;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/student")
public class studentcontroller {
    @Autowired
    private studentservice studentservice;
    @GetMapping("/fetch")
    public List<student> getstudentdetails(){
        return studentservice.getstudentdetails();

    }
    @GetMapping("fetch/{id}")
    public student getstudentdetailsbyid(@PathVariable Long id)
    {
        return studentservice.getstudentdetailsbyid(id);

    }
    @PostMapping("/insert")
    public student insertdata(@RequestBody student student)
    {
        return studentservice.insertdata(student);
    }
    @PutMapping("/update/{id}")
    public student updatedata(@PathVariable Long id,@RequestBody student student1)
    {
        return studentservice.updatedata(id,student1);

    }
    @DeleteMapping("/delete/{id}")
    public String deletedata(@PathVariable Long id)
    {
        return studentservice.deletedata(id);
    }


}
