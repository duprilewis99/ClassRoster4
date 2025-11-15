package com.mthree.classroster.dao;

import com.mthree.classroster.dto.Student;

import java.util.List;

public interface ClassRosterDao {


    Student addStudent(String studdentId, Student student) throws ClassRosterPersistenceException;

    List<Student> getAllStudents() throws ClassRosterPersistenceException;


    Student getStudent(String studentId) throws ClassRosterPersistenceException;

    Student removeStudent(String studentId) throws ClassRosterPersistenceException;
}
