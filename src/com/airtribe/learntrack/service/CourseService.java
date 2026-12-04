package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.exception.InvalidInputException;
import com.airtribe.learntrack.util.IdGenerator;
import com.airtribe.learntrack.util.InputValidator;

import java.util.ArrayList;
import java.util.List;

public class CourseService {
    private final List<Course> courses = new ArrayList<>();

    public Course addCourse(String courseName, String description, int durationInWeeks)
            throws InvalidInputException {
        if (!InputValidator.isNotBlank(courseName)) {
            throw new InvalidInputException("Course name is required.");
        }
        if (!InputValidator.isPositive(durationInWeeks)) {
            throw new InvalidInputException("Duration must be a positive number of weeks.");
        }

        int id = IdGenerator.getNextCourseId();
        Course course = new Course(id, courseName.trim(),
                description == null ? "" : description.trim(),
                durationInWeeks, true);
        courses.add(course);
        return course;
    }

    public Course addCourse(String courseName, int durationInWeeks)
            throws InvalidInputException {
        return addCourse(courseName, "", durationInWeeks);
    }

    public void removeCourse(int id) throws EntityNotFoundException {
        Course course = findById(id);
        courses.remove(course);
    }

    public void deactivateCourse(int id) throws EntityNotFoundException {
        Course course = findById(id);
        course.setActive(false);
    }

    public void activateCourse(int id) throws EntityNotFoundException {
        Course course = findById(id);
        course.setActive(true);
    }

    public Course updateCourse(int id, String courseName, String description, Integer durationInWeeks)
            throws EntityNotFoundException, InvalidInputException {
        Course course = findById(id);

        if (InputValidator.isNotBlank(courseName)) {
            course.setCourseName(courseName.trim());
        }
        if (description != null) {
            course.setDescription(description.trim());
        }
        if (durationInWeeks != null) {
            if (!InputValidator.isPositive(durationInWeeks)) {
                throw new InvalidInputException("Duration must be positive.");
            }
            course.setDurationInWeeks(durationInWeeks);
        }
        return course;
    }

    public List<Course> listCourses() {
        return new ArrayList<>(courses);
    }

    public List<Course> listActiveCourses() {
        List<Course> active = new ArrayList<>();
        for (Course c : courses) {
            if (c.isActive()) {
                active.add(c);
            }
        }
        return active;
    }

    public Course findById(int id) throws EntityNotFoundException {
        for (Course c : courses) {
            if (c.getId() == id) {
                return c;
            }
        }
        throw new EntityNotFoundException("Course", id);
    }

    public int count() {
        return courses.size();
    }
}
