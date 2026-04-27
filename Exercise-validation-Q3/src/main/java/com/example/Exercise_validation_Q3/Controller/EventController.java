package com.example.Exercise_validation_Q3.Controller;

import com.example.Exercise_validation_Q3.Api.ApiResponse;
import com.example.Exercise_validation_Q3.Modle.Event;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("api/v1/event")
public class EventController {

    ArrayList<Event> events = new ArrayList<>();

    @GetMapping("/get")
    public ResponseEntity<ArrayList<Event>> getEvents() {
        return ResponseEntity.status(200).body(events);
    }

    @PostMapping("/add")
    public ResponseEntity<ApiResponse> addEvent(@RequestBody @Valid Event event, Errors errors) {
        if (errors.hasErrors()) {
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(new ApiResponse(message));
        }
        events.add(event);
        return ResponseEntity.status(200).body(new ApiResponse("Event added successfully"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<ApiResponse> updateEvent(@PathVariable String id, @RequestBody @Valid Event event, Errors errors) {
        if (errors.hasErrors()) {
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(new ApiResponse(message));
        }
        for (int i = 0; i < events.size(); i++) {
            if (events.get(i).getId().equals(id)) {
                events.set(i, event);
                return ResponseEntity.status(200).body(new ApiResponse("Event updated successfully"));
            }
        }
        return ResponseEntity.status(404).body(new ApiResponse("Event with id " + id + " not found"));

    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<ApiResponse> deleteEvent(@PathVariable String id) {

        for (int i = 0; i < events.size(); i++) {
            if (events.get(i).getId().equals(id)) {
                events.remove(i);
                return ResponseEntity.status(200).body(new ApiResponse("Event deleted successfully"));
            }
        }
        return ResponseEntity.status(404).body(new ApiResponse("Event with id " + id + " not found"));
    }

    @PutMapping("/change-capacity/{id}")
    public ResponseEntity<ApiResponse> changeCapacity(@PathVariable String id, @RequestBody int capacity) {
        if (capacity <= 25) {
            return ResponseEntity.status(400).body(new ApiResponse("Capacity must be more than 25"));
        }
        for (Event event : events) {
            if (event.getId().equals(id)) {
                event.setCapacity(capacity);
                return ResponseEntity.status(200).body(new ApiResponse("Event capacity changed successfully"));
            }
        }
        return ResponseEntity.status(404).body(new ApiResponse("Event with id " + id + " not found"));
    }

    @GetMapping("get/by-ID/{id}")
    public ResponseEntity<?> searchById(@PathVariable String id) {
        for (Event e : events) {
            if (e.getId().equals(id)) {
                return ResponseEntity.status(200).body(e);
            }
        }
        return ResponseEntity.status(404).body(new ApiResponse("Event with id " + id + " not found"));
    }
}
