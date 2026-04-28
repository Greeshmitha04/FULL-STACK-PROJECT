package com.klu.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "lessons")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Lesson {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private String duration;

    @Column(length = 1000)
    private String videoUrl;

    @Column(length = 3000)
    private String notes;

    @Column(length = 1000)
    private String downloadUrl;

    @ManyToOne
    @JoinColumn(name = "module_id")
    private CourseModule module;
}