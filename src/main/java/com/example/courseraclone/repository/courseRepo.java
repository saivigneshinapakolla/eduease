package com.example.courseraclone.repository;

import com.example.courseraclone.model.course;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface courseRepo extends JpaRepository<course, Integer> {

    List<course> findAll();
//    Optional<course> getCourseById(courseId);
}
