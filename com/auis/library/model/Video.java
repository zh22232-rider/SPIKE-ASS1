package com.auis.library.model;

public final class Video extends LibraryItem {
    
    public Video(String libraryID, String title, String describtion){
        super(libraryID, title, describtion); 
    }

    public double getFineRate(){
        return 1.00; 
    }
}
