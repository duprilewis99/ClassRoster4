package com.mthree.service;

import com.mthree.dao.DVDLibararyDao;
import com.mthree.dao.DVDLibrarayPresisstanceException;
import com.mthree.dao.DVDLibraryAuditDao;
import com.mthree.dto.DVDLibrary;

import java.util.List;

public class DVDLibraryServiceLayerImpl implements  DVDLibrarayServiceLayer{

    DVDLibararyDao dao;
    DVDLibraryAuditDao auditDao;

public DVDLibraryServiceLayerImpl(DVDLibararyDao dao,  DVDLibraryAuditDao auditDao ){
        this.dao=dao;
        this.auditDao=auditDao;
    }
    @Override
    public void createDVD(DVDLibrary dvdLibrary) throws DVDDuplicateIdException, DVDLibrarayValidationException, DVDLibrarayPresisstanceException {


        if (dao.getDVD(dvdLibrary.getTitle()) != null) {
            throw new DVDDuplicateIdException(
                    "Error could not create  dvd "+ dvdLibrary.getTitle()+ "alreadly exist"
            );

        }
        validate(dvdLibrary);
        dao.addDVDLibrary(dvdLibrary.getTitle(),dvdLibrary);
        //this dvd was succesfully cretaed now write bto the audt log
        auditDao.writeAuditEntry("DVD " + dvdLibrary.getTitle()+ "created");
    }

    @Override
    public List<DVDLibrary> getAllDVDs() throws DVDLibrarayPresisstanceException {
        return dao.getAllDVDs();
    }

    @Override
    public DVDLibrary getDVD(String title) throws DVDLibrarayPresisstanceException {
        return dao.getDVD(title);
    }

    @Override
    public DVDLibrary editDVD(String title, DVDLibrary updatedDVD) throws DVDLibrarayPresisstanceException {
        return dao.editDVD(title,updatedDVD);
    }

    @Override
    public DVDLibrary removeDVD(String title) throws DVDLibrarayPresisstanceException {

        DVDLibrary removedDVD= dao.removeDVD(title);
        auditDao.writeAuditEntry(" DVD " + title+ " REMOVED");
        return removedDVD;
    }




    private void validate(DVDLibrary dvdLibrary) throws DVDLibrarayValidationException{

    if (dvdLibrary.getTitle()==null
        ||dvdLibrary.getTitle().trim().length()==0
        || dvdLibrary.getRealeaseDate()==null
        || dvdLibrary.getRealeaseDate().length() ==0
        || dvdLibrary.getMPAARating()== null
        || dvdLibrary.getMPAARating().trim().length()==0
        || dvdLibrary.getDirectorsName()==null
        || dvdLibrary.getDirectorsName().trim().length()==0
        || dvdLibrary.getStudio()==null
        || dvdLibrary.getStudio().trim().length()==0
        || dvdLibrary.getUserRatingNote()==null
        || dvdLibrary.getUserRatingNote().trim().length()==0){

        throw new DVDLibrarayValidationException(
                "Error All feilds realeaseDate MPAARating directorsName private String studio private String userRatingNote are required;");


    }
    }
}
