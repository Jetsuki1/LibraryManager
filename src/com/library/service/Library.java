package com.library.service;

import com.library.model.*;
import java.util.ArrayList;

public class Library {
    private ArrayList<LibraryItem> items = new ArrayList<>();

    public void add(LibraryItem item){
        items.add(item);
    }
    public void remove(LibraryItem item){
        items.remove(item);
    }
    public void update(int index, LibraryItem newItem){
        items.set(index, newItem);
    }
    public ArrayList<LibraryItem> getAll(){
        return items;
    }
    public ArrayList<LibraryItem> search(String keyword){
        ArrayList<LibraryItem> results = new ArrayList<>();
        keyword = keyword.toLowerCase();

        for (LibraryItem item : items){
            boolean match = item.getTitle().toLowerCase().contains(keyword);
            if (item instanceof Book){
                Book book = (Book) item;
                if(book.getAuthor().toLowerCase().contains(keyword)){
                    match = true;
                }
            }
            if(match){
                results.add(item);
            }
        }
        return results;
    }
}
