package com.mthree.service;

import com.mthree.dao.DVDLibrarayPresisstanceException;
import com.mthree.dto.DVDLibrary;

import java.util.List;

public interface DVDLibrarayServiceLayer {
    void createDVD(DVDLibrary dvdLibrary) throws DVDDuplicateIdException,DVDLibrarayValidationException, DVDLibrarayPresisstanceException;

    List<DVDLibrary> getAllDVDs() throws DVDLibrarayPresisstanceException;


    DVDLibrary getDVD(String title) throws DVDLibrarayPresisstanceException;

    DVDLibrary editDVD(String title, DVDLibrary updatedDVD) throws DVDLibrarayPresisstanceException;

    DVDLibrary removeDVD(String title) throws DVDLibrarayPresisstanceException;

}
