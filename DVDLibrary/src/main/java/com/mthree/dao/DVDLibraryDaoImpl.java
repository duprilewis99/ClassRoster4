package com.mthree.dao;

import com.mthree.dto.DVDLibrary;

import java.io.*;
import java.util.*;

public class DVDLibraryDaoImpl implements DVDLibararyDao{
    public static final String  LIBRARY_FILE="library.txt";
    public  static final String DELIMETER="::";
        private Map <String, DVDLibrary> dvds=new HashMap<>();

    @Override
    public DVDLibrary addDVDLibrary(String title, DVDLibrary dvdLibrary) throws DVDLibrarayPresisstanceException {
        loadLibrary();
        DVDLibrary prevDVD=dvds.put(title,dvdLibrary);
        writeLibrary();
        return prevDVD;
    }

    @Override
    public List<DVDLibrary> getAllDVDs() throws DVDLibrarayPresisstanceException {
        loadLibrary();
        return new ArrayList<DVDLibrary>(dvds.values());

    }

    @Override
    public DVDLibrary getDVD(String title) throws DVDLibrarayPresisstanceException {
        loadLibrary();
        return dvds.get(title);
    }

    @Override
    public DVDLibrary editDVD(String title, DVDLibrary updatedDVD) throws DVDLibrarayPresisstanceException {
        loadLibrary();
       DVDLibrary  existingDVD=dvds.get(title);// gets the dvd base don user inputed title



        // Check if the DVD exists
        if (existingDVD == null) {//checks if the dvd title exist
            System.out.println("DVD not found.");
            return null; // Return null if the DVD does not exist
        }




        DVDLibrary newDVD=dvds.put(title,updatedDVD);// places the new values of the dvd where the key aka title is.
        writeLibrary();

        return  newDVD;
    }

    @Override
    public DVDLibrary removeDVD(String title) throws DVDLibrarayPresisstanceException {
        loadLibrary();
        DVDLibrary removedDVD=dvds.remove(title);
        writeLibrary();
        return removedDVD;
    }


    private DVDLibrary  unmarshallingDVD(String dvdAsText){
        String [] dvdTokens= dvdAsText.split(DELIMETER);//this splits the values read in by the delemieter.

        String dvdTitle=dvdTokens[0];

        DVDLibrary dvdFromFile= new DVDLibrary(dvdTitle);

        dvdFromFile.setRealeaseDate(dvdTokens[1]);
        dvdFromFile.setMPAARating(dvdTokens[2]);
        dvdFromFile.setDirectorsName(dvdTokens[3]);
        dvdFromFile.setStudio(dvdTokens[4]);
        dvdFromFile.setUserRatingNote(dvdTokens[5]);

        return dvdFromFile;

    }

    private void loadLibrary() throws DVDLibrarayPresisstanceException {

            Scanner scanner;

            try {
                // Create Scanner for reading the file
                scanner = new Scanner(
                        new BufferedReader(
                                new FileReader(LIBRARY_FILE)));
            } catch (FileNotFoundException e) {
                throw new DVDLibrarayPresisstanceException(
                        "-_- Could not load Library data into memory.", e);
            }
            //holds current line read in.
            String currentLine;
            // holds most recent dvd unmarshalled
            DVDLibrary currentDVD;

            while(scanner.hasNextLine()){
                // get the next line in the file
                currentLine= scanner.nextLine();
                // unmarshall the line into a dvd object
                currentDVD=unmarshallingDVD(currentLine);

                dvds.put(currentDVD.getTitle(), currentDVD);
            }
            scanner.close();

    }

    private String marshalldvd(DVDLibrary aDVD){

        String dvdAsText=aDVD.getTitle()+ DELIMETER;

        dvdAsText += aDVD.getRealeaseDate()+ DELIMETER;

        dvdAsText += aDVD.getMPAARating()+ DELIMETER;
        dvdAsText += aDVD.getDirectorsName()+DELIMETER;

        dvdAsText += aDVD.getStudio()+DELIMETER;
        dvdAsText += aDVD.getUserRatingNote();

        return dvdAsText;
    }


    private void writeLibrary() throws DVDLibrarayPresisstanceException {


        PrintWriter out;

        try {
            out = new PrintWriter(new FileWriter(LIBRARY_FILE));
        } catch (IOException e) {
            throw new DVDLibrarayPresisstanceException(
                    "Could not save student data.", e);
        }

        String dvdAsText;
        List<DVDLibrary> dvdList = this.getAllDVDs();

        for (DVDLibrary currentDVD : dvdList){
            dvdAsText=marshalldvd(currentDVD);
            out.println(dvdAsText);
            out.flush();
        }
        out.close();
    }

}
