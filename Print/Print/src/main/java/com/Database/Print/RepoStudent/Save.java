package com.Database.Print.RepoStudent;

import com.Database.Print.Entity.Student;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.util.List;

@Repository
public class Save {

    @Autowired
    private JdbcTemplate jdbc;

    public JdbcTemplate getJdbc() {
        return jdbc;
    }

    public void setJdbc(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public void save(Student s){
        String sql= " insert into student(studentId,studentName,studentCourse) values(?,?,?)";
        int raw= jdbc.update(sql, s.getStudentId(),s.getStudentName(),s.getStudentCourse());
    }

    public List<Student> print(){
        String sql = " select * from student";
        RowMapper<Student> mapper= (ResultSet rs, int rowNum) -> {
            Student s= new Student();
            s.setStudentId(rs.getInt("studentId"));
            s.setStudentName(rs.getString("studentName"));
            s.setStudentCourse(rs.getString("studentCourse"));
            return s;

        };

        return jdbc.query(sql,mapper);
    }
}
