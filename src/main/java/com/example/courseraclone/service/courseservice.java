package com.example.courseraclone.service;
import com.example.courseraclone.model.course;
import com.example.courseraclone.repository.courseRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class courseservice {
    @Autowired
      private courseRepo courseRepo;
    public List<course> getAllCourses(){
        return courseRepo.findAll();
    }
    public Optional<course> getCourseById(Integer courseId){
        return courseRepo.findById(courseId);
    }
    public course saveCourse(course newCourse){
        return courseRepo.save(newCourse);
    }
}
