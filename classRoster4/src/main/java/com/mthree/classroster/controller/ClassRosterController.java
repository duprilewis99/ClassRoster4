package com.mthree.classroster.controller;


import com.mthree.classroster.dao.ClassRosterDao;
import com.mthree.classroster.dao.ClassRosterPersistenceException;
import com.mthree.classroster.dto.Student;
import com.mthree.classroster.service.ClassRosterDataValidationException;
import com.mthree.classroster.service.ClassRosterDuplicateIdException;
import com.mthree.classroster.service.ClassRosterServiceLayer;
import com.mthree.classroster.ui.ClassRosterView;

import java.util.List;

public class ClassRosterController {


        private ClassRosterView view;
        private ClassRosterServiceLayer service ;

        public ClassRosterController(ClassRosterView view, ClassRosterServiceLayer service){
            this.service = service;
            this.view = view;
        }
        public void run() throws ClassRosterPersistenceException {
            boolean keepGoing = true;
            int menuSelection = 0;
            try {
                while (keepGoing) {
                    menuSelection = getMenuSelection();


                    switch (menuSelection) {
                        case 1:
                            listStudnets();
                            break;
                        case 2:
                            addStudent();
                            break;
                        case 3:
                            viewStudent();
                            break;
                        case 4:
                            removeStudent();
                            break;
                        case 5:
                            keepGoing = false;
                            break;
                        default:
                            unKnownCommand();

                    }

                }
                exitMessage();
            } catch (ClassRosterPersistenceException e) {
                view.displayErrorMessage(e.getMessage());
            }
        }

        private int getMenuSelection() {
            return view.printMenuAndGetSelection();
        }

        private void addStudent() throws ClassRosterPersistenceException {
            view.displayCreateStudentBanner();
            boolean hasErrors = false;
            do {
                Student currentStudent = view.getNewStudentInfo();
                try {
                    service.createStudent(currentStudent);
                    view.displayCreateSuccessBanner();
                    hasErrors = false;
                } catch (ClassRosterDuplicateIdException | ClassRosterDataValidationException e) {
                    hasErrors = true;
                    view.displayErrorMessage(e.getMessage());
                }
            }while (hasErrors);
            }


        private void listStudnets() throws ClassRosterPersistenceException {
            view.displayDisplayAllBanner();
            List<Student> studentList = service.getAllStudents();
            view.displayStudentList(studentList);
        }

        private void viewStudent() throws ClassRosterPersistenceException {
            view.displayCreateStudentBanner();
            String studentId = view.getStudentIdChoice();
            Student student = service.getStudent(studentId);
            view.displayStudent(student);

        }

private void removeStudent() throws ClassRosterPersistenceException {
            view.displayRemoveStudentBanner();
            String studentId = view.getStudentIdChoice();
            Student removeStudent = service.removeStudent(studentId);
            view.displayRemoveResult(removeStudent);
}

private void unKnownCommand(){
            view.displayUnknownCommandBanner();
}

private void exitMessage(){
            view.displayExitBanner();
}

    }

