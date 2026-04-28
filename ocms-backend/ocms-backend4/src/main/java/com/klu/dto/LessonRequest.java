package com.klu.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class LessonRequest {
    private String title;
    private String duration;
    private String videoUrl;
    private String notes;
    private String downloadUrl;
}