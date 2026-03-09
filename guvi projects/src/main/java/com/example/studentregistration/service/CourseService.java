package com.example.studentregistration.service;

import com.example.studentregistration.dto.CourseRequest;
import com.example.studentregistration.entity.Course;
import com.example.studentregistration.exception.ResourceNotFoundException;
import com.example.studentregistration.repository.CourseRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CourseService {

    private final CourseRepository courseRepository;

    public CourseService(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }

    public Course createCourse(CourseRequest request) {
        Course course = new Course();
        updateFromRequest(course, request);
        return courseRepository.save(course);
    }

    public List<Course> getAllCourses() {
        return courseRepository.findAll();
    }

    public Course getCourseById(Long id) {
        return courseRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Course not found with id: " + id));
    }

    public Course updateCourse(Long id, CourseRequest request) {
        Course course = getCourseById(id);
        updateFromRequest(course, request);
        return courseRepository.save(course);
    }

    public void deleteCourse(Long id) {
        Course course = getCourseById(id);
        courseRepository.delete(course);
    }

    private void updateFromRequest(Course course, CourseRequest request) {
        course.setName(request.getName());
        course.setDurationWeeks(request.getDurationWeeks());
        course.setInstructorName(request.getInstructorName());
        course.setFee(request.getFee());
        course.setAvailableSeats(request.getAvailableSeats());
    }
}

