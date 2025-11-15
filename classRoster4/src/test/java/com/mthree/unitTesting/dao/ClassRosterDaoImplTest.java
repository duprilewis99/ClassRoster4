package com.mthree.unitTesting.dao;

import com.mthree.classroster.dao.ClassRosterDao;
import com.mthree.classroster.dao.ClassRosterDaoImpl;
import com.mthree.classroster.dto.Student;
import org.junit.jupiter.api.*;

import java.io.FileWriter;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ClassRosterDaoImplTest {
    ClassRosterDao testDao;
    public ClassRosterDaoImplTest(){

    }

    @BeforeAll
    public static void setUpClass(){

    }

    @AfterAll
    public static void tearDownClass(){}

    @BeforeEach
    void setUp()throws Exception {
        String testFile = "testroster.txt";
        new FileWriter(testFile);
        testDao = new ClassRosterDaoImpl(testFile);
    }

    @AfterEach
    void tearDown() {
    }

    @Test
   public void testAddGetStudent() throws Exception {

        String studentId="0001";
        Student student = new Student(studentId);
        student.setFirstName("Ada");
        student.setLastName("LoveLace");
        student.setCohort("Java- may-1845");

        //add student to the dao
        testDao.addStudent(studentId, student);
        // get the student from the dao
        Student retrievedStudent = testDao.getStudent(studentId);

        assertEquals(student.getStudentId(),retrievedStudent.getStudentId(),"Checking studnet ID");
        assertEquals(student.getFirstName(),retrievedStudent.getFirstName(),"Checking student name");
        assertEquals(student.getLastName(), retrievedStudent.getLastName(),"Checking student last name");
        assertEquals(student.getCohort(),retrievedStudent.getCohort(),"Checking the students cohort");
    }

    @Test
    void testAddGetAllStudents() throws Exception{
        //create the first student
        Student firstStudent = new Student("0001");
        firstStudent.setFirstName("Ada");
        firstStudent.setLastName("Lovelace");
        firstStudent.setCohort("java-may-1845");

        //create our secodn student
        Student secondStudent = new Student("0002");
        secondStudent.setFirstName("Charles");
        secondStudent.setLastName("Babbage");
        secondStudent.setCohort(".NET-May-1845");


        testDao.addStudent(firstStudent.getStudentId(), firstStudent);
        testDao.addStudent(secondStudent.getStudentId(), secondStudent);
        //retrive a list of all students in the dao
        List<Student> allStudents = testDao.getAllStudents();
        assertNotNull(allStudents, "The list must not be null");
        assertEquals(2, allStudents.size(), "List of students should have been 2 students");

        // then the specifics
        assertTrue(testDao.getAllStudents().contains(firstStudent), "The list of students should include Ada");
        assertTrue(testDao.getAllStudents().contains(secondStudent), "the list of students should inclide charles");
    }
public void testRemoveStudent()throws Exception{
        //create two new students
    Student studentOne = new Student("0001");
    studentOne.setFirstName("Ada");
    studentOne.setLastName("Lovelylace");
    studentOne.setCohort("Java-may-1945");

    Student studentTwo = new Student("0001");
    studentTwo.setFirstName("charles");
    studentTwo.setLastName("Babbage");
    studentTwo.setCohort(".NET-May-1945");


    testDao.addStudent(studentOne.getStudentId(),studentOne);
    testDao.addStudent(studentOne.getStudentId(),studentTwo);

    //remove the first student -Ada

    Student removedStudent = testDao.removeStudent(studentOne.getStudentId());

    //check if the right object was removed
    assertEquals(removedStudent,studentOne,"The removed studentshould be ada");

    //get all students
    List<Student> allStudents = testDao.getAllStudents();
    //first check genral contents of the list
    assertNotNull(allStudents,"ALl Students list should not be null");
    assertEquals(1, allStudents.size(), "all students should only have one studnent ");
    //then the soecifics
    assertFalse(allStudents.contains(studentOne), "All studnets should not include Ada");

    assertTrue(allStudents.contains(studentTwo),"All students should not include charles");

    //remove second student
    removedStudent = testDao.removeStudent(studentTwo.getStudentId());
    //check if the correct object was removed
    assertEquals(removedStudent, studentTwo,"The removed studnet should be charles");
    //retrieve all studnets again and cchack the list
    allStudents =testDao.getAllStudents();
    //check the contents of the list it should be empty
    assertTrue(allStudents.isEmpty(), "The retireved list odf stuendyts should be empty");

    //try to get both studnets by their old id - they should be null!
    Student retrievedStudent =testDao.getStudent(studentOne.getStudentId());
    assertNull(retrievedStudent);

    retrievedStudent = testDao.getStudent(studentTwo.getStudentId());
    assertNull(retrievedStudent,"Charles was removed, should be null");

    }


    @Test
    void getStudent() {
    }

    @Test
    void removeStudent() {
    }

    @Test
    void loadRoster() {
    }
}