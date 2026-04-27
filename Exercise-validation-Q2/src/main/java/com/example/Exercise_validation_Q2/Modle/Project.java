package com.example.Exercise_validation_Q2.Modle;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Project {
    @NotEmpty(message = "id should not be empty")
    @Size(min = 3, message = "id length must be more than 2 characters")
    private String id;
    @NotEmpty(message =  " title should not empty")
    @Size(min = 9, message = "title must be more than 8 characters")
    private String title ;
    @NotEmpty(message =  "description should not empty")
    @Size(min = 16, message = "description must be more than15 characters")
    private String description;
    @NotNull(message =  "status should not empty")
    @Pattern(regexp = "^(Not Started|in Progress|Completed)$",
            message = "Status must be 'Not Started' or 'in Progress' or 'Completed' only")
    private String status;
    @NotEmpty(message =  "company Name should not empty")
    @Size(min = 7, message = "company must be more than 6 characters")
    private String companyName;
}
