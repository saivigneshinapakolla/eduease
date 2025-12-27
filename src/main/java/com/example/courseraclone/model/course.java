package com.example.courseraclone.model;
import jakarta.annotation.Nullable;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.*;
@Entity
@Table(name = "courses")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class course {
    @Id @GeneratedValue(strategy = GenerationType.AUTO)
    Integer courseid;
    @Column(nullable = false)
    String courseName;
    String courseDescription;
    String tags;
    Integer duration;
    @Column(nullable = false)
    LocalDate listedOn;
    @Column(nullable = false)
    Double price;
}
