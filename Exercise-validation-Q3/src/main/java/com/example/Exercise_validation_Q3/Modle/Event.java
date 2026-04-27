package com.example.Exercise_validation_Q3.Modle;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.format.annotation.NumberFormat;

import java.util.Date;
@Data
@AllArgsConstructor
public class Event {
    @NotEmpty(message = "id should not be empty")
    @Size(min = 3, message = "id length must be more than 2 characters")
    private String id;
    @NotEmpty(message =  " title should not empty")
    @Size(min = 16, message = "description must be more than 15 characters")
    private String description;
    @NotNull(message =  "capacity should not empty")
    @PositiveOrZero
    @Min(value = 26, message = "capacity must be more than 25")
    private int capacity;
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+3")
    private Date startDate;
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+3")
    private Date endDate ;
}
