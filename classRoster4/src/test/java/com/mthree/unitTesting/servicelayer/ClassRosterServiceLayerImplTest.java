package com.mthree.unitTesting.servicelayer;

import com.mthree.classroster.dao.ClassRosterAuditDao;
import com.mthree.classroster.dao.ClassRosterDao;
import com.mthree.classroster.dao.ClassRosterPersistenceException;
import com.mthree.classroster.dto.Student;
import com.mthree.classroster.service.ClassRosterDataValidationException;
import com.mthree.classroster.service.ClassRosterDuplicateIdException;
import com.mthree.classroster.service.ClassRosterServiceLayer;
import com.mthree.classroster.service.ClassRosterServiceLayerImpl;
import com.mthree.unitTesting.dao.ClassRosterAuditDaoStubImpl;
import com.mthree.unitTesting.dao.ClassRosterDaoStubImpl;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import static org.junit.jupiter.api.Assertions.*;

class ClassRosterServiceLayerImplTest {


    private ClassRosterServiceLayer service;

    public ClassRosterServiceLayerImplTest(){/*
        ClassRosterDao dao = new ClassRosterDaoStubImpl();
        ClassRosterAuditDao auditDao = new ClassRosterAuditDaoStubImpl();
        service = new ClassRosterServiceLayerImpl(dao,auditDao);
*/
        ApplicationContext ctx = new ClassPathXmlApplicationContext("applicationContext.xml");
        service = ctx.getBean("serviceLayer", ClassRosterServiceLayer.class);
    }

@Test
    public void testCreateValidStudent(){
        Student student = new Student("0002");
        student.setFirstName("charles");
        student.setLastName("Babbage");
        student.setCohort(".Net-May-1845");
        //act
        try{
            service.createStudent(student);
        }catch (                ClassRosterDuplicateIdException
        | ClassRosterDataValidationException
                |ClassRosterPersistenceException e){
            //asert
            fail("Student was valid . No Exception should have been thrown ");
        }
    }

@Test
    public void testCreateDuplicateIdStudent(){
        //arange
        Student student = new Student("0001");
        student.setFirstName("charles");
        student.setLastName("Babbage");
        student.setCohort(" .Net-May-1845");

        //Act

        try{
            service.createStudent(student);
            fail("Expected DupeId Exception was nit thrown");
        }catch (ClassRosterDataValidationException | ClassRosterPersistenceException e){
           // assert
           fail("Incorrent exception was thrown") ;
        }catch (ClassRosterDuplicateIdException e){
            return ;
        }
    }
 @Test
public void testGetAllStudents() throws Exception {
    //arange
    Student testClone = new Student("0001");
    testClone.setFirstName("Ada");
    testClone.setLastName("Lovelace");
    testClone.setCohort("Java-May-1845");
    assertEquals(1, service.getAllStudents().size(), "Should only have one studnet");
    assertTrue(service.getAllStudents().contains(testClone),"the only student should be ada");
}

@Test
public void testGetStudent()throws Exception {
    Student testClone = new Student("0001");
    testClone.setFirstName("Ada");
    testClone.setLastName("Lovelace");
    testClone.setCohort("Java-May-1845");

    Student shouldBeAda = service.getStudent("0001");
    assertNotNull(shouldBeAda, "getting 0001 should not be null");
    assertEquals(testClone, shouldBeAda, "student stored under 0001 should be ada");

    Student shouldBeNull = service.getStudent("0042");
    assertNull(shouldBeNull, "Getting 0042 should be NUll.");
}
@Test
public void testRemoveStudent() throws Exception{
        Student testClone = new Student("0001");
        testClone.setFirstName("Ada");
        testClone.setLastName("Lovelace");
        testClone.setCohort("Java-May-1845");

        Student shouldBeAda = service.removeStudent("0001");
        assertNotNull(shouldBeAda, "Removing 0001 should be not null");
        assertEquals(testClone, shouldBeAda,"Student removed from 0001 should be ada");
        Student shouldBeNull = service.removeStudent("0042");
        assertNull(shouldBeNull, "Removing 0042 should be null");
}


    @BeforeEach
    void setUp() {
    }

    @AfterEach
    void tearDown() {
    }

    @Test
    void createStudent() {
    }

    @Test
    void getAllStudents() {
    }

    @Test
    void getStudent() {
    }

    @Test
    void removeStudent() {
    }
}