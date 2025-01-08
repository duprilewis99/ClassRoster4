package com.mthree.dao;

import com.mthree.dto.DVDLibrary;

import java.util.List;

public interface DVDLibararyDao {
 DVDLibrary addDVDLibrary(String title, DVDLibrary dvdLibrary) throws DVDLibrarayPresisstanceException;

  List<DVDLibrary> getAllDVDs() throws DVDLibrarayPresisstanceException;

  DVDLibrary getDVD(String title) throws DVDLibrarayPresisstanceException;

  DVDLibrary editDVD(String title, DVDLibrary updatedDVD) throws DVDLibrarayPresisstanceException;

  DVDLibrary removeDVD(String title) throws DVDLibrarayPresisstanceException;

}
