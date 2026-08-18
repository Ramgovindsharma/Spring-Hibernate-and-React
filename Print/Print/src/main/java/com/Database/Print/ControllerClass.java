package com.Database.Print;

import com.Database.Print.Entity.Student;
import com.Database.Print.ServiceStudent.SaveStudent;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/students")
@CrossOrigin(origins = "http://localhost:5173")
public class ControllerClass {

   private final SaveStudent studentIs;

    public ControllerClass(SaveStudent studentIs) {
        this.studentIs = studentIs;
    }

    @PostMapping
    public void addStudent(Student s){
        studentIs.saveStudent(s);

    }

    @GetMapping
    public List<Student> printStudent(){
        System.out.println(studentIs.printStudent());
        return studentIs.printStudent();
    }

}
