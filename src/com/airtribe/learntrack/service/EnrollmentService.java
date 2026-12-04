package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Enrollment;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.exception.InvalidInputException;
import com.airtribe.learntrack.util.IdGenerator;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class EnrollmentService {
    private final List<Enrollment> enrollments = new ArrayList<>();
    private final StudentService studentService;
    private final CourseService courseService;

    public EnrollmentService(StudentService studentService, CourseService courseService) {
        this.studentService = studentService;
        this.courseService = courseService;
    }

    public Enrollment enroll(int studentId, int courseId)
            throws EntityNotFoundException, InvalidInputException {
        return enroll(studentId, courseId, LocalDate.now(), "ACTIVE");
    }

    public Enrollment enroll(int studentId, int courseId, String status)
            throws EntityNotFoundException, InvalidInputException {
        return enroll(studentId, courseId, LocalDate.now(), status);
    }

    public Enrollment enroll(int studentId, int courseId, LocalDate enrollmentDate, String status)
            throws EntityNotFoundException, InvalidInputException {
        studentService.findById(studentId);
        courseService.findById(courseId);

        for (Enrollment e : enrollments) {
            if (e.getStudentId() == studentId
                    && e.getCourseId() == courseId
                    && "ACTIVE".equalsIgnoreCase(e.getStatus())) {
                throw new InvalidInputException(
                        "Student " + studentId + " is already actively enrolled in course " + courseId);
            }
        }

        int id = IdGenerator.getNextEnrollmentId();
        Enrollment enrollment = new Enrollment(id, studentId, courseId, enrollmentDate, status);
        enrollments.add(enrollment);
        return enrollment;
    }

    public Enrollment updateStatus(int enrollmentId, String newStatus)
            throws EntityNotFoundException {
        Enrollment e = findById(enrollmentId);
        e.setStatus(newStatus);
        return e;
    }

    public List<Enrollment> listEnrollments() {
        return new ArrayList<>(enrollments);
    }

    public List<Enrollment> findByStudentId(int studentId) {
        List<Enrollment> result = new ArrayList<>();
        for (Enrollment e : enrollments) {
            if (e.getStudentId() == studentId) {
                result.add(e);
            }
        }
        return result;
    }

    public Enrollment findById(int id) throws EntityNotFoundException {
        for (Enrollment e : enrollments) {
            if (e.getId() == id) {
                return e;
            }
        }
        throw new EntityNotFoundException("Enrollment", id);
    }

    public int count() {
        return enrollments.size();
    }
}
