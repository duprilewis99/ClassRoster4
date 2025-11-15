package com.mthree.classroster.service;

import com.mthree.classroster.controller.ClassRosterController;

public class ClassRosterDuplicateIdException extends Exception {

    public ClassRosterDuplicateIdException(String message) {

        super(message);
    }

    public ClassRosterDuplicateIdException(String message, Throwable cause){

        super(message,cause);
    }


}
