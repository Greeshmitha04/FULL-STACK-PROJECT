package com.klu.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CourseRequest {
    private String title;
    private String category;
    private String level;
    private String price;
    private String thumbnail;
    private String description;
}