package com.example.web_jejen.controller;
import com.example.web_jejen.model.Course;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

    @RestController
    @RequestMapping("/courses")
    public class CourseController {

        private List<Course> courses = new ArrayList<>();
        private int currentId = 1;

        @PostMapping
        public Course createCourse(@RequestBody Course course) {
            course.setId(currentId++);
            courses.add(course);
            return course;
        }

        @GetMapping
        public List<Course> getAllCourses() {
            return courses;
        }

        @GetMapping("/{id}")
        public Course getCourseById(@PathVariable int id) {
            Optional<Course> course = courses.stream()
                    .filter(c -> c.getId() == id)
                    .findFirst();
            return course.orElse(null);
        }

        @PutMapping("/{id}")
        public Course updateCourse(@PathVariable int id, @RequestBody Course updatedCourse) {
            for (Course course : courses) {
                if (course.getId() == id) {
                    course.setSubject(updatedCourse.getSubject());
                    course.setCredit(updatedCourse.getCredit());
                    course.setLecturerName(updatedCourse.getLecturerName());
                    return course;
                }
            }
            return null;
        }

        @DeleteMapping("/{id}")
        public String deleteCourse(@PathVariable int id) {
            boolean removed = courses.removeIf(c -> c.getId() == id);
            return removed ? "Course deleted successfully." : "Course not found.";
}
    }
