package com.example.studentregistration.service;

import com.example.studentregistration.dto.StudentRequest;
import com.example.studentregistration.entity.Course;
import com.example.studentregistration.entity.Student;
import com.example.studentregistration.exception.BadRequestException;
import com.example.studentregistration.exception.ResourceNotFoundException;
import com.example.studentregistration.repository.CourseRepository;
import com.example.studentregistration.repository.StudentRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
public class StudentService {

    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;

    public StudentService(StudentRepository studentRepository,
                          CourseRepository courseRepository) {
        this.studentRepository = studentRepository;
        this.courseRepository = courseRepository;
    }

    @Transactional
    public Student createStudent(StudentRequest request) {
        Course course = courseRepository.findById(request.getCourseId())
                .orElseThrow(() -> new ResourceNotFoundException("Course not found"));

        if (course.getAvailableSeats() <= 0) {
            throw new BadRequestException("No seats available for this course");
        }

        boolean exists = studentRepository.existsByEmailAndRegisteredCourse_Id(
                request.getEmail(), request.getCourseId());
        if (exists) {
            throw new BadRequestException("Student already registered for this course");
        }

        Student student = new Student();
        student.setName(request.getName());
        student.setEmail(request.getEmail());
        student.setPhone(request.getPhone());
        student.setRegisteredCourse(course);
        student.setEnrollmentDate(LocalDate.now());
        student.setActive(request.getActive() == null ? Boolean.TRUE : request.getActive());

        course.setAvailableSeats(course.getAvailableSeats() - 1);
        courseRepository.save(course);
        return studentRepository.save(student);
    }

    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    public Student getStudentById(Long id) {
        return studentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found"));
    }

    @Transactional
    public Student updateStudent(Long id, StudentRequest request) {
        Student student = getStudentById(id);
        Course newCourse = courseRepository.findById(request.getCourseId())
                .orElseThrow(() -> new ResourceNotFoundException("Course not found"));

        Course oldCourse = student.getRegisteredCourse();
        if (oldCourse != null && !oldCourse.getId().equals(newCourse.getId())) {
            if (newCourse.getAvailableSeats() <= 0) {
                throw new BadRequestException("No seats available for the new course");
            }
            oldCourse.setAvailableSeats(oldCourse.getAvailableSeats() + 1);
            newCourse.setAvailableSeats(newCourse.getAvailableSeats() - 1);
            courseRepository.save(oldCourse);
            courseRepository.save(newCourse);
            student.setRegisteredCourse(newCourse);
        }

        student.setName(request.getName());
        student.setEmail(request.getEmail());
        student.setPhone(request.getPhone());
        if (request.getActive() != null) {
            student.setActive(request.getActive());
        }

        return studentRepository.save(student);
    }

    @Transactional
    public void deleteStudent(Long id) {
        Student student = getStudentById(id);
        Course course = student.getRegisteredCourse();
        if (course != null) {
            course.setAvailableSeats(course.getAvailableSeats() + 1);
            courseRepository.save(course);
        }
        studentRepository.delete(student);
    }

    public List<Student> searchByName(String name) {
        return studentRepository.findByNameContainingIgnoreCase(name);
    }

    public List<Student> filterByCourse(Long courseId) {
        return studentRepository.findByRegisteredCourse_Id(courseId);
    }
}

