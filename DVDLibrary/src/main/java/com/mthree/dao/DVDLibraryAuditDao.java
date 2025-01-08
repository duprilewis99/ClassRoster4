package com.mthree.dao;

public interface DVDLibraryAuditDao {
    public void writeAuditEntry(String entry) throws DVDLibrarayPresisstanceException;
}
