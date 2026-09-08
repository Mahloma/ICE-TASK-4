package com.campus.lab;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class StudentManagerTest {
    private StudentManager studentManager;

    @BeforeEach
    void setUp() {
        studentManager = new StudentManager();
    }

    @Test
    void shouldRegisterAndSearchForStudent() {
        Student student = new Student(
                "ST001",
                "Lethabo",
                StudentType.POSTGRADUATE
        );

        assertTrue(studentManager.registerStudent(student));
        assertSame(student, studentManager.searchStudent("ST001"));
    }

    @Test
    void shouldPreventDuplicateStudentNumber() {
        assertTrue(studentManager.registerStudent(
                new Student("ST001", "Student One", StudentType.POSTGRADUATE)
        ));

        assertFalse(studentManager.registerStudent(
                new Student("ST001", "Student Two", StudentType.SHORT_COURSE)
        ));
    }
}
