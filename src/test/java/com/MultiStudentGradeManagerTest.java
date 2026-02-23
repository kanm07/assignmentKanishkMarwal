package com;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

public class MultiStudentGradeManagerTest {

    @Test
    void testMultipleStudentsIndependent() {
        MultiStudentGradeManager manager = new MultiStudentGradeManager();

        manager.addStudent("Kanishk");
        manager.addStudent("Manish");

        manager.addMarks("Kanishk", 80);
        manager.addMarks("Manish", 40);

        assertEquals(80.0, manager.calculateAverage("Kanishk"));
        assertEquals(40.0, manager.calculateAverage("Manish"));
    }

    @Test
    void testResultPerStudent() {
        MultiStudentGradeManager manager = new MultiStudentGradeManager();

        manager.addStudent("A");
        manager.addMarks("A", 50);

        manager.addStudent("B");
        manager.addMarks("B", 20);

        assertEquals("PASS", manager.getResult("A"));
        assertEquals("FAIL", manager.getResult("B"));
    }

    @Test
    void testAddMarksToNonExistentStudent() {
        MultiStudentGradeManager manager = new MultiStudentGradeManager();

        assertThrows(IllegalArgumentException.class, () -> {
            manager.addMarks("Unknown", 50);
        });
    }

    @Test
    void testGetTopper() {
        MultiStudentGradeManager manager = new MultiStudentGradeManager();

        manager.addStudent("Kanishk");
        manager.addMarks("Kanishk", 60);

        manager.addStudent("Manish");
        manager.addMarks("Manish", 90);

        assertEquals("Manish", manager.getTopper());
    }

    @Test
    void testNoStudentsAdded() {
        MultiStudentGradeManager manager = new MultiStudentGradeManager();

        assertThrows(IllegalStateException.class, () -> {
            manager.getTopper();
        });
    }
}