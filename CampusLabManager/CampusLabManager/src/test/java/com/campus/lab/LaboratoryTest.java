package com.campus.lab;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class LaboratoryTest {
    private Laboratory laboratory;
    private UndergraduateStudent studentOne;
    private UndergraduateStudent studentTwo;

    @BeforeEach
    void setUp() {
        laboratory = new Laboratory();
        studentOne = new UndergraduateStudent(
                "UG001", "Student One",
                StudentType.UNDERGRADUATE, "Computer Science"
        );
        studentTwo = new UndergraduateStudent(
                "UG002", "Student Two",
                StudentType.UNDERGRADUATE, "Information Technology"
        );
    }

    @Test
    void shouldAllocateComputerSuccessfully() {
        assertTrue(laboratory.allocate(1, studentOne));
        assertEquals(1, studentOne.getComputerNumber());
        assertEquals(11, laboratory.getAvailableComputers());
        assertEquals(1, laboratory.getOccupiedComputers());
    }

    @Test
    void shouldPreventDuplicateComputerAllocation() {
        assertTrue(laboratory.allocate(1, studentOne));

        assertFalse(laboratory.allocate(1, studentTwo));
        assertNull(studentTwo.getComputerNumber());

        assertFalse(laboratory.allocate(2, studentOne));
        assertEquals(1, studentOne.getComputerNumber());
    }

    @Test
    void shouldReleaseComputerAndMakeItAvailableAgain() {
        assertTrue(laboratory.allocate(5, studentOne));
        assertEquals(1, laboratory.getOccupiedComputers());

        laboratory.releaseForStudent(studentOne);

        assertNull(studentOne.getComputerNumber());
        assertEquals(0, laboratory.getOccupiedComputers());
        assertEquals(12, laboratory.getAvailableComputers());
        assertTrue(laboratory.isAvailable(5));
    }

    @Test
    void shouldRejectInvalidComputerNumbers() {
        assertFalse(laboratory.allocate(0, studentOne));
        assertFalse(laboratory.allocate(13, studentOne));
        assertFalse(laboratory.isValidComputerNumber(0));
        assertFalse(laboratory.isValidComputerNumber(13));
    }
}
