package com.example.courseraclone.controller;

import com.example.courseraclone.model.course;
import com.example.courseraclone.service.courseservice;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/courses")
public class coursecontroller {
     @Autowired
     courseservice courseservice;
     @GetMapping("/allcourses")
     public List<course> getAllCourses(){
         return courseservice.getAllCourses();
     }
     @GetMapping("/{courseId}")
     public Optional<course> getCourseBycourseid(@PathVariable Integer courseId){
         return courseservice.getCourseById(courseId);
     }
     @PostMapping("/")
     public course saveCourse(@RequestBody course newCourse){
         return courseservice.saveCourse(newCourse);
     }
}
