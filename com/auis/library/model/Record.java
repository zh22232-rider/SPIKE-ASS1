package com.auis.library.model;

import java.time.LocalDate;

public class Record {
    private final String auisID; 
    private final LibraryItem item; 
    private final LocalDate borrowDate; 
    private final LocalDate duedate; 

    public Record(final String auisID, final LibraryItem item, LocalDate borrowDate){
        this.duedate = borrowDate.plusWeeks(2); 
        this.auisID = auisID; 
        this.borrowDate = borrowDate; 
        this.item = item; 
    } 

    public String getAuisID(){
        return auisID; 
    }
    public LibraryItem getItem(){
        return item; 
    }
    public LocalDate getDueDate(){
        return duedate; 
    }
    public LocalDate getBorrowDate(){
        return borrowDate; 
    }
}
