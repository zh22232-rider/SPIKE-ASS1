package com.auis.library.app;


import com.auis.library.model.*;
import com.auis.library.service.LibraryManager;

public class LibrarySys {
    public static void main(String[] args) {
        LibraryManager Sara = new LibraryManager();

        // Creating various materials
        LibraryItem book1 = new Book("B1", "Java Advanced", "6th Sem Textbook");
        LibraryItem vid1 = new Video("V1", "OOP Lecture", "Recorded Session");
        LibraryItem paper1 = new TechnicalPaper("P1", "AI Trends", "Research Paper");

        // Simulating librarian actions
        System.out.println("Librarian login... Processing requests...");
        
        Sara.lendItem("ID001", book1);
        Sara.lendItem("ID001", vid1);
        Sara.lendItem("ID001", paper1);

        // Test the 5-item limit by giving one user many items
        Sara.lendItem("ID001", new Book("B2", "Math", "Desc"));
        Sara.lendItem("ID001", new Book("B3", "Physics", "Desc"));
        Sara.lendItem("ID001", new Book("B4", "History", "Should fail")); 
    }
}
