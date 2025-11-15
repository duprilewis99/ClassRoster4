package com.mthree.classroster.service;

import com.mthree.classroster.dao.ClassRosterAuditDao;
import com.mthree.classroster.dao.ClassRosterDao;
import com.mthree.classroster.dao.ClassRosterPersistenceException;
import com.mthree.classroster.dto.Student;

import java.util.List;

public class ClassRosterServiceLayerImpl implements ClassRosterServiceLayer {
    ClassRosterDao dao;
    ClassRosterAuditDao audtDao;
    public ClassRosterServiceLayerImpl(ClassRosterDao dao, ClassRosterAuditDao auditDao){
        this.dao= dao;
        this.audtDao = auditDao;
    }

    @Override
    public void createStudent(Student student) throws ClassRosterDuplicateIdException, ClassRosterDataValidationException, ClassRosterPersistenceException {
        if (dao.getStudent(student.getStudentId())!= null){
            throw new ClassRosterDuplicateIdException(
                    "Error: Coulkd not create Student. Student Id"
                    + student.getStudentId()
                    + "alreadly Exists"
            );
        }
        validateStudentData(student);
        dao.addStudent(student.getStudentId(),student);

        audtDao.writeAuditEntry("Student " + student.getStudentId() + " Created.");
    }

    @Override
    public List<Student> getAllStudents() throws ClassRosterPersistenceException {
        return dao.getAllStudents();
    }

    @Override
    public Student getStudent(String studentId) throws ClassRosterPersistenceException {
        return dao.getStudent(studentId);
    }

    @Override
    public Student removeStudent(String studentId) throws ClassRosterPersistenceException {
        Student removedStudent = dao.removeStudent(studentId);

        audtDao.writeAuditEntry("Student " + studentId + " Removed");
        return removedStudent;
    }


    private  void validateStudentData(Student student) throws ClassRosterDataValidationException{
        if(student.getFirstName()==null
                || student.getFirstName().trim().length() == 0
                || student.getLastName() == null
                || student.getLastName().trim().length() == 0
                || student.getCohort() == null
                || student.getCohort().trim().length() ==0){
            throw new ClassRosterDataValidationException(
                    "Error: All feilds [First Name, Last Name, Cohort] are required.");

        }

    }
}
