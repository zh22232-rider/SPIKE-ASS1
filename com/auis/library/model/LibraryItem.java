package com.auis.library.model;

public abstract class LibraryItem{

    protected final String libraryID;       // I want the ID of an item to be permeanet 
    protected String title; 
    protected String description; 
    

   /* public LibraryItem(String libraryID, String title){
        this.libraryID = libraryID; 
        this.title = title; 
    }*/

    public LibraryItem(String libraryID, String title, String desctiption){
        this.libraryID = libraryID; 
        this.title = title; 
        this.description = desctiption; 
    }


    public final void displayBasicInfo(){
        System.out.println("Here is the details of the item");
        System.out.printf("title : %s.%nID: %s.%n", libraryID, title);
        System.out.println(description);
    }


    public abstract double getFineRate(); 

    public String getLibraryID(){
        return libraryID; 
    }
    public String getTitle(){
        return title; 
    }

    
}
