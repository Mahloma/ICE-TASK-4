package com.campus.lab;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class StudentManager {
    private final ArrayList<Student> students;

    public StudentManager() {
        students = new ArrayList<>();
    }

    public boolean registerStudent(Student student) {
        if (student == null || student.getStudentNumber() == null
                || student.getStudentNumber().isBlank()
                || searchStudent(student.getStudentNumber()) != null) {
            return false;
        }

        students.add(student);
        return true;
    }

    public Student searchStudent(String studentNumber) {
        if (studentNumber == null) {
            return null;
        }

        for (Student student : students) {
            if (student.getStudentNumber().equalsIgnoreCase(studentNumber.trim())) {
                return student;
            }
        }
        return null;
    }

    public boolean updateStudent(String studentNumber, String name,
                                 StudentType type, String course) {
        Student student = searchStudent(studentNumber);

        if (student == null || name == null || name.isBlank() || type == null) {
            return false;
        }

        // A student's number remains the unique identifier.
        student.setStudentName(name.trim());
        student.setStudentType(type);

        if (student instanceof UndergraduateStudent undergraduate) {
            if (type == StudentType.UNDERGRADUATE) {
                if (course == null || course.isBlank()) {
                    return false;
                }
                undergraduate.setCourse(course.trim());
            } else {
                // If the type changes away from undergraduate, remove the
                // computer allocation before changing the type.
                undergraduate.setComputerNumber(null);
            }
        } else if (type == StudentType.UNDERGRADUATE) {
            // This case is handled by the application by replacing the
            // Student with an UndergraduateStudent.
            return false;
        }

        return true;
    }

    public boolean replaceWithUndergraduate(String studentNumber,
                                            String name, String course) {
        Student oldStudent = searchStudent(studentNumber);

        if (oldStudent == null || name == null || name.isBlank()
                || course == null || course.isBlank()) {
            return false;
        }

        int index = students.indexOf(oldStudent);
        UndergraduateStudent undergraduate = new UndergraduateStudent(
                oldStudent.getStudentNumber(),
                name.trim(),
                StudentType.UNDERGRADUATE,
                course.trim()
        );
        students.set(index, undergraduate);
        return true;
    }

    public boolean deleteStudent(String studentNumber) {
        Student student = searchStudent(studentNumber);
        if (student == null) {
            return false;
        }

        students.remove(student);
        return true;
    }

    public List<Student> getStudents() {
        return students;
    }

    public void sortByNumber() {
        students.sort(Comparator.comparing(
                Student::getStudentNumber,
                String.CASE_INSENSITIVE_ORDER
        ));
    }

    public void sortByName() {
        students.sort(Comparator.comparing(
                Student::getStudentName,
                String.CASE_INSENSITIVE_ORDER
        ));
    }

    public void displayStudents() {
        if (students.isEmpty()) {
            System.out.println("No students are registered.");
            return;
        }

        System.out.println("\n================ REGISTERED STUDENTS ================");
        for (Student student : students) {
            System.out.println(student);
        }
        System.out.println("======================================================");
    }
}
