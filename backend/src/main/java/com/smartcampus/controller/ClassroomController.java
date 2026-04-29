package com.smartcampus.controller;
import java.util.Map;
import com.smartcampus.model.Classroom;
import com.smartcampus.service.ClassroomService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/classrooms")
@CrossOrigin(origins = "*")
public class ClassroomController {
    @Autowired
    private ClassroomService classroomService;

    @GetMapping
    public ResponseEntity<?> getAllClassrooms() {
        return ResponseEntity.ok(classroomService.getAllClassrooms());
    }

    @GetMapping("/available")
    public ResponseEntity<?> getAvailable() {
        return ResponseEntity.ok(classroomService.getAvailableClassrooms());
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getClassroom(@PathVariable Long id) {
        return ResponseEntity.ok(classroomService.getClassroomById(id));
    }

    @PostMapping("/{id}/simulate")
    public ResponseEntity<?> simulate(@PathVariable Long id) {
        classroomService.simulateOccupancy(id);
        return ResponseEntity.ok(Map.of("message", "Occupancy simulated"));
    }
}

