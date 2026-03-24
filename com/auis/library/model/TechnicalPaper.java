package com.auis.library.model;

public class TechnicalPaper extends LibraryItem {
    public TechnicalPaper(String libraryID, String title, String describtion){
        super(libraryID, title, describtion); 
    }

    public double getFineRate(){
        return 2.00; 
    }
    
}
