package com.example.Exercise_validation_Q2.Controller;

import com.example.Exercise_validation_Q2.Api.ApiResponse;
import com.example.Exercise_validation_Q2.Modle.Project;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("api/v1/project")
public class ProjectController {

    ArrayList<Project> projects = new ArrayList<>();

    @GetMapping("/get")
    public ResponseEntity<ArrayList<Project>> getProject(){
        return ResponseEntity.status(200).body(projects);
    }
@PostMapping("/add")
    public ResponseEntity<ApiResponse> addProject(@RequestBody @Valid Project project, Errors errors){
        if(errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(new ApiResponse(message));
        }
        projects.add(project);
        return ResponseEntity.status(200).body(new ApiResponse("project added successfully "));
    }
    @PutMapping("/update/{id}")
    public ResponseEntity<ApiResponse> updateProject(@PathVariable String id, @RequestBody @Valid  Project project, Errors errors) {
        if(errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(new ApiResponse(message));
        }
        for (int i = 0; i < projects.size(); i++) {
            if (projects.get(i).getId().equals(id)){
                projects.set(i, project);
                return ResponseEntity.status(200).body(new ApiResponse("Project updated successfully"));
            }

        }
        return ResponseEntity.status(404).body(new ApiResponse("project with this id " + id + " not found"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<ApiResponse> deleteProject(@PathVariable String id) {
        for (int i = 0; i < projects.size(); i++) {
            if (projects.get(i).getId().equals(id)) {
                projects.remove(i);
                return ResponseEntity.status(200).body(new ApiResponse("project deleted successfully"));

            }
        }
        return ResponseEntity.status(404).body(new ApiResponse("project with this id " + id + " not found"));
    }

    @PutMapping("/update/status/{id}/{updatedStatus}")
    public ResponseEntity<ApiResponse> updateProjectStatus(@PathVariable String id, @PathVariable String updatedStatus) {
        for (Project p : projects) {
            if (p.getId().equals(id)) {
                String currentStatus = p.getStatus();
                if (currentStatus.equalsIgnoreCase("Not Started")) {
                    if (updatedStatus.equalsIgnoreCase("in Progress")) {
                        p.setStatus("in Progress");
                        return ResponseEntity.status(200).body(new ApiResponse("Project status updated to in Progress"));
                    } else {
                        return ResponseEntity.status(400).body(new ApiResponse("Project status should go from 'Not Started' to 'in Progress' first"));
                    }
                }
                if (currentStatus.equalsIgnoreCase("in Progress")) {
                    if (updatedStatus.equalsIgnoreCase("Completed")) {
                        p.setStatus("Completed");
                        return ResponseEntity.status(200).body(new ApiResponse("Project status updated to Completed"));
                    } else {
                        return ResponseEntity.status(400).body(new ApiResponse("from 'in Progress' status you can only move to 'Completed' status"));
                    }
                }
                if (currentStatus.equalsIgnoreCase("Completed")) {
                    return ResponseEntity.status(400).body(new ApiResponse("Project status is already Completed "));
                }
            }
        }
        return ResponseEntity.status(404).body(new ApiResponse("Project with id " + id + " not found"));
    }


    @GetMapping("/get/by-title/{title}")
    public ResponseEntity<?> searchByGivenTitle(@PathVariable String title) {
        for (Project p : projects) {
            if (p.getTitle().equalsIgnoreCase(title)) {
                return ResponseEntity.status(200).body(p);
            }

        }
        return ResponseEntity.status(404).body(new ApiResponse("project with this title " + title + " not found"));
    }
    @GetMapping("/get/projects-for-one-company/{companyName}")
    public ResponseEntity<?> getProjectForOneCompany(@PathVariable String companyName) {
        ArrayList<Project> projectsInOneCompany = new ArrayList<>();
        for (Project p : projects) {
            if (p.getCompanyName().equalsIgnoreCase(companyName)) {
                projectsInOneCompany.add(p);
            }
        }
        if (projectsInOneCompany.isEmpty()) {
            return ResponseEntity.status(404).body(new ApiResponse("No projects found for company: " + companyName));
        }
        return ResponseEntity.status(200).body(projectsInOneCompany);
    }

}
