package com.mthree.classroster;

import com.mthree.classroster.controller.ClassRosterController;
import com.mthree.classroster.dao.*;
import com.mthree.classroster.service.ClassRosterServiceLayer;
import com.mthree.classroster.service.ClassRosterServiceLayerImpl;
import com.mthree.classroster.ui.ClassRosterView;
import com.mthree.classroster.ui.UserIO;
import com.mthree.classroster.ui.UserIOConsoleImpl;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class App {
    public static void main(String[] args) throws ClassRosterPersistenceException {
       /* UserIO io = new UserIOConsoleImpl();
        ClassRosterAuditDao auditDao = new ClassRosterAuditDaoImpl();
        ClassRosterDao dao = new ClassRosterDaoImpl();
        ClassRosterServiceLayer service = new ClassRosterServiceLayerImpl(dao, auditDao);
        ClassRosterView view = new ClassRosterView(io);
        ClassRosterController controller = new ClassRosterController(view, service);


        */

        ApplicationContext ctx=
                new ClassPathXmlApplicationContext("applicationContext.xml");
        ClassRosterController controller = ctx.getBean("controller",ClassRosterController.class);
        controller.run();

    }
}
