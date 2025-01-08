package com.mthree.view;

import com.mthree.dto.DVDLibrary;

import java.util.List;

public class DVDLibraryView {



        private UserIO io ;
        public DVDLibraryView(UserIO io){
            this.io=io;
        }

        public int printMenuAndGetSelection() {
            io.print("Main Menu");
            io.print("1. List DVDs");
            io.print("2. Add new DVD to Library");
            io.print("3. View a DVD");
            io.print("4. Remove a DVD");
            io.print("5. Edit DVD");
            io.print("6. Exit");


            return io.readInt("Please select from the above choices.", 1, 5);
        }

        public DVDLibrary getNewDVDInfo(){
            String title= io.readString("Please enter DVD Title");
            String Release_date= io.readString("Please eneter DVD realease date ");
            String MPAArating=io.readString("Please enter DVD MPAA rating");
            String directorName=io.readString("Please enter DVD Directors Name");
            String studio= io.readString("please enter the DVD studio ");
            String userrating= io.readString("Please enter DVD userrating");
            DVDLibrary currentDVD=new DVDLibrary(title);
            currentDVD.setRealeaseDate(Release_date);
            currentDVD.setMPAARating(MPAArating);
            currentDVD.setDirectorsName(directorName);
            currentDVD.setStudio(studio);
            currentDVD.setUserRatingNote(userrating);

            return currentDVD;
        }


        public  void  displayCreateDVDBnner(){
            io.print("=== Create DVD ===");
        }

        public void displaySuceessBanner(){
            io.readString("DVD sucessfully created. Please hit enter to cotinue");

        }


        public void displayDVDList(List<DVDLibrary> dvdList){
            for (DVDLibrary currentdvd:dvdList){
                String dvdInfo=String.format("#%s : %s %s %s %s",
                        currentdvd.getTitle(),
                        currentdvd.getRealeaseDate(),
                        currentdvd.getMPAARating(),
                        currentdvd.getDirectorsName(),
                        currentdvd.getStudio(),
                        currentdvd.getUserRatingNote());
                io.print(dvdInfo);
            }
io.readString("Please hit enter to continue");
        }

        public void displayDisplayAllBanner(){
            io.print("=== Display All DVDS ===");

        }

        public void displydisplayDVDBanner(){
            io.print("=== Display DVD ===");

        }

        public void displayDVD(DVDLibrary dvd){
            if (dvd!=null){
                io.print(dvd.getTitle());
                io.print(dvd.getRealeaseDate());
                io.print(dvd.getMPAARating());
                io.print(dvd.getDirectorsName());
                io.print(dvd.getStudio());
                io.print(dvd.getUserRatingNote());
            }else{
                io.print("No such student exist");
            }
            io.readString("please hit enter to continue");

        }


        public String getDVDTitle(){
           return io.readString("What is the title of the dvd");

        }


        public void displayDisplayEditDVDBanner(){
            io.print("=== Edit DVD ===");
        }

        public  DVDLibrary getUpdatedDVDInfo(String title){

            String Release_date= io.readString("Please eneter DVD realease date ");
            String MPAArating=io.readString("Please enter DVD MPAA rating");
            String directorName=io.readString("Please enter DVD Directors Name");
            String studio= io.readString("please enter the DVD studio ");
            String userrating= io.readString("Please enter DVD userrating");
            DVDLibrary currentDVD=new DVDLibrary(title);
            currentDVD.setRealeaseDate(Release_date);
            currentDVD.setMPAARating(MPAArating);
            currentDVD.setDirectorsName(directorName);
            currentDVD.setStudio(studio);
            currentDVD.setUserRatingNote(userrating);

            return currentDVD;
        }

        public void displayDisplayRemoveDVD(){
            io.print("=== REMOVE DVD ===");
        }

        public void displayRemoveDVD(DVDLibrary dvdRecord){
            if(dvdRecord!=null){
                io.print("DVD Succesfully Removed");
            }else{
                io.print("No Such record");
            }
            io.readString("Please hit enter to continue");
        }
        public void displayExitMessge(){
            io.print(" Good Bye!!");
        }
        public void displayUnknownCommand(){
            io.print("Unkown Command!!");
        }


        public void displayDisplayErrorMessege(String errorMsg){
            io.print("== ERROR ===");
            io.print(errorMsg);
        }






 }
