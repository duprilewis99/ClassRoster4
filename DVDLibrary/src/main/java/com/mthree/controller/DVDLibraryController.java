package com.mthree.controller;
import com.mthree.dao.DVDLibararyDao;
import com.mthree.dao.DVDLibrarayPresisstanceException;
import com.mthree.dto.DVDLibrary;
import com.mthree.service.DVDDuplicateIdException;
import com.mthree.service.DVDLibrarayServiceLayer;
import com.mthree.service.DVDLibrarayValidationException;
import com.mthree.view.DVDLibraryView;
import com.mthree.view.UserIO;

import java.util.List;

public class DVDLibraryController {
    //private DVDLibraryView view;

        private DVDLibrarayServiceLayer service;
        private UserIO io ;
        private DVDLibraryView view;
       // private DVDLibararyDao dao;
        public DVDLibraryController(DVDLibraryView view, DVDLibrarayServiceLayer service){
            this.view=view;
            this.service=service;
        }
    public void run() {
        boolean keepGoing = true;
        int menuSelection = 0;
        try {
            while (keepGoing) {

                menuSelection = getMenuSelection();

                switch (menuSelection) {
                    case 1:
                        listDVDS();
                        break;
                    case 2:
                        createDVD();
                        break;
                    case 3:
                        viewDVD();
                        break;
                    case 4:
                        removeDVD();
                        break;
                    case 5:
                        editDVD();
                        break;
                    case 6:
                        keepGoing = false;
                        break;
                    default:
                        unKnownCommand();
                }

            }
            exitMessage();
        } catch (DVDLibrarayPresisstanceException e) {
            view.displayDisplayErrorMessege(e.getMessage());
        }
    }
    private int getMenuSelection() {
        return view.printMenuAndGetSelection();
    }


    private void createDVD() throws DVDLibrarayPresisstanceException {

        view.displayCreateDVDBnner();
        boolean hasErros=false;
        do{
            DVDLibrary newDVD= view.getNewDVDInfo();
            try{
                service.createDVD(newDVD);
                view.displaySuceessBanner();
                hasErros=false;
            }catch (DVDDuplicateIdException| DVDLibrarayValidationException e){
                hasErros=true;
                view.displayDisplayErrorMessege(e.getMessage());
            }
        }while(hasErros);



    }

    private void listDVDS() throws DVDLibrarayPresisstanceException {
        view.displayDisplayAllBanner();
        List<DVDLibrary> dvdList=service.getAllDVDs();
        view.displayDVDList(dvdList);

    }

    private void viewDVD() throws DVDLibrarayPresisstanceException {
       view.displydisplayDVDBanner();
       String dvd =view.getDVDTitle();
       DVDLibrary dvdinfo=service.getDVD(dvd);
       view.displayDVD(dvdinfo);

    }

private void editDVD() throws DVDLibrarayPresisstanceException {
 view.displayDisplayEditDVDBanner();
 String title=view.getDVDTitle();
 DVDLibrary updatedDVD=view.getUpdatedDVDInfo(title);
 service.editDVD(title,updatedDVD);

}

private void removeDVD() throws DVDLibrarayPresisstanceException {
view.displayDisplayRemoveDVD();
String dvdTitle=view.getDVDTitle();
DVDLibrary removedDVD =service.removeDVD(dvdTitle);
view.displayRemoveDVD(removedDVD);

}
public void unKnownCommand(){
   view.displayUnknownCommand();

}

public void exitMessage(){
      view.displayExitMessge();
}

    }

