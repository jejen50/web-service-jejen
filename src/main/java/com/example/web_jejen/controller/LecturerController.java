package com.example.web_jejen.controller;

import com.example.web_jejen.model.Lecturer;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/lecturers")
public class LecturerController {

    private List<Lecturer> lecturers = new ArrayList<>();
    private int currentId = 1;

    @PostMapping
    public Lecturer createLecturer(@RequestBody Lecturer lecturer) {
        lecturer.setId(currentId++);
        lecturers.add(lecturer);
        return lecturer;
    }

    @GetMapping
    public List<Lecturer> getAllLecturers() {
        return lecturers;
    }

    @GetMapping("/{id}")
    public Lecturer getLecturerById(@PathVariable int id) {
        Optional<Lecturer> lecturer = lecturers.stream()
                .filter(l -> l.getId() == id)
                .findFirst();
        return lecturer.orElse(null);
    }

    @PutMapping("/{id}")
    public Lecturer updateLecturer(@PathVariable int id, @RequestBody Lecturer updatedLecturer) {
        for (Lecturer lecturer : lecturers) {
            if (lecturer.getId() == id) {
                lecturer.setName(updatedLecturer.getName());
                lecturer.setEmail(updatedLecturer.getEmail());
                lecturer.setDepartment(updatedLecturer.getDepartment());
                return lecturer;
            }
        }
        return null;
    }

    @DeleteMapping("/{id}")
    public String deleteLecturer(@PathVariable int id) {
        boolean removed = lecturers.removeIf(l -> l.getId() == id);
        return removed ? "Lecturer deleted successfully." : "Lecturer not found.";
}
}
