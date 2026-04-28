package com.klu.entity;

import java.time.LocalDate;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "assignments")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Assignment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private LocalDate deadline;

    @Column(length = 3000)
    private String instructions;

    private String referenceFile;

    @ManyToOne
    @JoinColumn(name = "course_id")
    private Course course;
}