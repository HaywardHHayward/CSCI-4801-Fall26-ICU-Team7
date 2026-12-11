package edu.icu.model;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class StudentTests {
    private final Student student = new Student("1234", "Firstie", "Lastie", "firstie.l@university.edu", "001", "test_image.png");
    @Test
    void VerifyStudentId() {
        assertEquals("1234", student.getStudentId());
    }

    @Test
    void VerifyStudentFirstName() {
        assertEquals("Firstie", student.getFirstName());
    }

    @Test
    void VerifyStudentLastName() {
        assertEquals("Lastie", student.getLastName());
    }

    @Test
    void VerifyStudentEmail() {
        assertEquals("firstie.l@university.edu", student.getEmail());
    }

    @Test
    void VerifyStudentSection() {
        assertEquals("001", student.getSection());
    }

    @Test
    void VerifyStudentImagePath() {
        assertEquals("test_image.png", student.getRefImagePath());
    }
}
