package com.library;

import com.library.model.*;
import com.library.service.Library;

public class Main {
    public static void main(String[] args){
        Library library = new Library();

        library.add(new Book("Diary of a Wimpy Kid", "Jeff Kinney", 2007, "Comedy"));
        library.add(new Book("Diary of a Wimpy Kid: Rodrick Rules", "Jeff Kinney", 2008, "Comedy"));
        library.add(new Magazine("National Geographic",2020,5));

        System.out.println("All items:");
        for (LibraryItem item : library.getAll()){
            System.out.println(item);
        }
        System.out.println("\nSearch 'kinney':");
        for (LibraryItem item : library.search("kinney")){
            System.out.println(item);
        }
        System.out.println("\nSearch 'geographic':");
        for (LibraryItem item : library.search("geographic")){
            System.out.println(item);
        }
        LibraryItem first = library.getAll().get(0);
        library.remove(first);
        System.out.println("\nAfter removing the first item: " + library.getAll().size() + " left");
    }
}
