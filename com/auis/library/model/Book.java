package com.auis.library.model;

public final class Book extends LibraryItem {
    public Book(String libraryID, String title, String describtion){
        super(libraryID, title, describtion);
    }

    public double getFineRate(){
        return 3.00; 
    }

    @Override
    public String toString(){
        return "Book's title: " + super.title + " ,and ID: " + super.libraryID; 
    } 

}
