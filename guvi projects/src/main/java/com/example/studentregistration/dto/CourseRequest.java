package com.example.studentregistration.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CourseRequest {

    @NotBlank
    private String name;

    @NotNull
    @Min(1)
    private Integer durationWeeks;

    private String instructorName;

    @Min(0)
    private Double fee;

    @NotNull
    @Min(0)
    private Integer availableSeats;
}

