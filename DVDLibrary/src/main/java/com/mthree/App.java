package com.mthree;

import com.mthree.controller.DVDLibraryController;
import com.mthree.dao.DVDLibararyDao;
import com.mthree.dao.DVDLibraryAuditDao;
import com.mthree.dao.DVDLibraryAuditDaoImpl;
import com.mthree.dao.DVDLibraryDaoImpl;
import com.mthree.service.DVDLibrarayServiceLayer;
import com.mthree.service.DVDLibraryServiceLayerImpl;
import com.mthree.view.DVDLibraryView;
import com.mthree.view.UserIO;
import com.mthree.view.UserIOConsoleImpl;

public class App {


    public static void main(String[] args) {
        UserIO io= new UserIOConsoleImpl();
        DVDLibraryView view= new DVDLibraryView(io);
        DVDLibararyDao myDao= new DVDLibraryDaoImpl();
        DVDLibraryAuditDao myAuditDao=new DVDLibraryAuditDaoImpl();
        DVDLibrarayServiceLayer myService=new DVDLibraryServiceLayerImpl(myDao, myAuditDao);
        DVDLibraryController controller=new DVDLibraryController(view, myService);
        controller.run();
    }
}
