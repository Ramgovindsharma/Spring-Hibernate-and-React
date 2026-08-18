package com.Database.Print.ServiceStudent;

import com.Database.Print.Entity.Student;
import com.Database.Print.RepoStudent.Save;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SaveStudent {

    Save s1;

    public SaveStudent(Save s1) {
        this.s1 = s1;
    }

    public void saveStudent(Student s){
             s1.save(s);
    }

    public List<Student> printStudent(){
        return s1.print();
    }

}
