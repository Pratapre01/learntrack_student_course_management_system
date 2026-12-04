# LearnTrack

A small console app in core Java to manage students, courses and enrollments. I built it as part of the Airtribe Java assignment. Everything lives in memory (ArrayLists), so the data is gone when you close the program. No database, no libraries, no streams.

## What it can do

Students
- add a student (email is optional)
- list all students
- search by id
- update details
- deactivate (I set `active = false` instead of deleting)

Courses
- add a course
- list all courses
- activate / deactivate

Enrollments
- enroll a student in a course
- list all enrollments
- list enrollments of one student
- mark an enrollment COMPLETED or CANCELLED

There is also a "Practice Session" option in the main menu. It fills in a few sample students, courses and enrollments so you don't have to type everything while testing.

## Project layout

```
src/com/airtribe/learntrack
    Main        menus and input only, calls the services
    entity      Person, Student, Trainer, Course, Enrollment
    service     StudentService, CourseService, EnrollmentService
    exception   EntityNotFoundException, InvalidInputException
    util        IdGenerator, InputValidator
docs            setup, JVM notes, design notes
```

## Class diagram

```mermaid
classDiagram
    class Person {
        -int id
        -String firstName
        -String lastName
        -String email
        +getDisplayName() String
    }
    class Student {
        -String batch
        -boolean active
        +getDisplayName() String
    }
    class Trainer {
        -String specialization
        -boolean active
        +getDisplayName() String
    }
    class Course {
        -int id
        -String courseName
        -String description
        -int durationInWeeks
        -boolean active
    }
    class Enrollment {
        -int id
        -int studentId
        -int courseId
        -LocalDate enrollmentDate
        -String status
    }
    class StudentService
    class CourseService
    class EnrollmentService
    class IdGenerator {
        -static int studentIdCounter
        -static int courseIdCounter
        -static int enrollmentIdCounter
        +getNextStudentId()$ int
        +getNextCourseId()$ int
        +getNextEnrollmentId()$ int
    }
    class Main

    Person <|-- Student
    Person <|-- Trainer
    StudentService o-- Student
    CourseService o-- Course
    EnrollmentService o-- Enrollment
    EnrollmentService --> StudentService
    EnrollmentService --> CourseService
    Enrollment ..> Student : studentId
    Enrollment ..> Course : courseId
    StudentService ..> IdGenerator
    CourseService ..> IdGenerator
    EnrollmentService ..> IdGenerator
    Main --> StudentService
    Main --> CourseService
    Main --> EnrollmentService
```

An Enrollment only stores the student id and course id, not the objects themselves. That is why those two arrows are dotted.

## Running it

From the project root:

```bash
mkdir out
javac -d out $(find src -name "*.java")
java -cp out com.airtribe.learntrack.Main
```

On Windows PowerShell the `$(find ...)` part won't work, so just run it from an IDE (IntelliJ / Eclipse) and start `Main.java`.

## More notes

- [docs/Setup_Instructions.md](docs/Setup_Instructions.md)
- [docs/JVM_Basics.md](docs/JVM_Basics.md)
- [docs/Design_Notes.md](docs/Design_Notes.md)
