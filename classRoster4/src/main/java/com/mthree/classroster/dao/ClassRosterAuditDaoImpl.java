package com.mthree.classroster.dao;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDate;
import java.time.LocalDateTime;

public class ClassRosterAuditDaoImpl implements ClassRosterAuditDao{
    public static final String Audit_File = "audit.txt";
    @Override
    public void writeAuditEntry(String entry) throws ClassRosterPersistenceException {
        PrintWriter out;

        try {
            out = new PrintWriter(new FileWriter(Audit_File, true));
        } catch (IOException e){
            throw new ClassRosterPersistenceException("Could not persist Audit Information.");}
        LocalDateTime timestamp = LocalDateTime.now();
        out.println(timestamp.toString()+ " : " + entry);
        out.flush();
        }

    }

