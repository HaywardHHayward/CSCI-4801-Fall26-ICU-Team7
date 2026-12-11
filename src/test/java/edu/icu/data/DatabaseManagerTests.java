package edu.icu.data;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import edu.icu.model.Student;

public class DatabaseManagerTests {

    Student tStudent = new Student("12345", "Test", "Student", "test@umn.edu", "Math", "refImageTest");
    private DatabaseManager testManager;
    private static final String DB_PATH = "icu.db";
    
    @BeforeEach
    public void setup(){
    testManager = new DatabaseManager(DB_PATH);
    testManager.upsertStudent(tStudent);

    }
    //Finish tests later 
    @Test
    public void findStudentByIdentifierTest(){
        //Found a bug, an extra [ is included in findStudentsByIdentifier
        assertEquals(tStudent.toString(), testManager.findStudentsByIdentifier("Test"));
    }
    @Test
    public void sumissionTest(){
        //Should get error
        testManager.logSubmission(tStudent.getStudentId(), "ACCEPTED", 1.0, null, tStudent.getRefImagePath());
        assertNotNull(testManager.getAllSubmissions());
    }
    @Test
    public void flaggedSubmissionTest(){
        //Should get error
        testManager.logSubmission(tStudent.getStudentId(), "FLAGGED", 0, null, tStudent.getRefImagePath());
        assertNotNull(testManager.getFlaggedOrOverriddenSubmissions());
    }
  
}
