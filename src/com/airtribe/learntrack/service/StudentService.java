package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.exception.InvalidInputException;
import com.airtribe.learntrack.util.IdGenerator;
import com.airtribe.learntrack.util.InputValidator;

import java.util.ArrayList;
import java.util.List;

public class StudentService {
    private final List<Student> students = new ArrayList<>();

    public Student addStudent(String firstName, String lastName, String email, String batch)
            throws InvalidInputException {
        if (!InputValidator.isNotBlank(firstName) || !InputValidator.isNotBlank(lastName)) {
            throw new InvalidInputException("First name and last name are required.");
        }
        if (email != null && !email.isBlank() && !InputValidator.isValidEmail(email)) {
            throw new InvalidInputException("Invalid email format.");
        }

        int id = IdGenerator.getNextStudentId();
        Student student = new Student(id, firstName.trim(), lastName.trim(),
                email != null ? email.trim() : null, batch, true);
        students.add(student);
        return student;
    }

    public Student addStudent(String firstName, String lastName, String batch)
            throws InvalidInputException {
        return addStudent(firstName, lastName, null, batch);
    }

    public Student addStudent(String firstName, String lastName)
            throws InvalidInputException {
        return addStudent(firstName, lastName, null, null);
    }

    public void removeStudent(int id) throws EntityNotFoundException {
        Student student = findById(id);
        students.remove(student);
    }

    public void deactivateStudent(int id) throws EntityNotFoundException {
        Student student = findById(id);
        student.setActive(false);
    }

    public Student updateStudent(int id, String firstName, String lastName, String email, String batch)
            throws EntityNotFoundException, InvalidInputException {
        Student student = findById(id);

        if (InputValidator.isNotBlank(firstName)) {
            student.setFirstName(firstName.trim());
        }
        if (InputValidator.isNotBlank(lastName)) {
            student.setLastName(lastName.trim());
        }
        if (email != null) {
            if (!email.isBlank() && !InputValidator.isValidEmail(email)) {
                throw new InvalidInputException("Invalid email format.");
            }
            student.setEmail(email.isBlank() ? null : email.trim());
        }
        if (batch != null) {
            student.setBatch(batch.trim());
        }
        return student;
    }

    public Student updateStudent(int id, String firstName, String lastName)
            throws EntityNotFoundException, InvalidInputException {
        return updateStudent(id, firstName, lastName, null, null);
    }

    public List<Student> listStudents() {
        return new ArrayList<>(students);
    }

    public List<Student> listActiveStudents() {
        List<Student> active = new ArrayList<>();
        for (Student s : students) {
            if (s.isActive()) {
                active.add(s);
            }
        }
        return active;
    }

    public Student findById(int id) throws EntityNotFoundException {
        for (Student s : students) {
            if (s.getId() == id) {
                return s;
            }
        }
        throw new EntityNotFoundException("Student", id);
    }

    public int count() {
        return students.size();
    }
}
