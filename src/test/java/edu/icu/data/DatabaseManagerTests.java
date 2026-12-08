package edu.icu.data;
import static org.junit.jupiter.api.Assertions.assertEquals;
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
        //Found a bug, an exrta [ is included in findStudentsByIdentifier
        assertEquals(tStudent.toString(), testManager.findStudentsByIdentifier("Test"));
    }

  
}
