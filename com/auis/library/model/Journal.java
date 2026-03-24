package com.auis.library.model;

public final class Journal extends LibraryItem {
    public Journal(String libraryID, String title, String describtion){
        super(libraryID, title, describtion); 
    }

     public double getFineRate(){
        return 3.00; 
    }
    
}
