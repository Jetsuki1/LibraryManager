package com.library.model;

public abstract class LibraryItem implements Borrowable {
    private static int nextId = 1;

    private int id;
    private String title;
    private int year;
    private boolean borrowed;
    private String borrower = "";

    public LibraryItem(String title, int year){
        this.id = nextId;
        nextId++;
        setTitle(title);
        setYear(year);
    }
    public abstract String getDetails();

    public int getId(){
        return id;
    }
    public String getTitle(){
        return title;
    }
    public void setTitle(String title){
        if(title.isEmpty()){
            throw new IllegalArgumentException("Title cannot be empty");
        }
        this.title = title;
    }
    public int getYear(){
        return year;
    }
    public void setYear(int year){
        int thisYear = java.time.Year.now().getValue();
        if (year < 1450 || year > thisYear){
            throw new IllegalArgumentException("Year must be between 1450 and " + thisYear);
        }
        this.year = year;
    }
    public boolean isBorrowed(){
        return borrowed;
    }
    public String getBorrower(){
        return borrower;
    }
    public String getStatus(){
        return borrowed ? "Borrowed" : "Available";
    }
    public void borrow(String name){
        borrowed = true;
        borrower = name;
    }
    public void returnItem(){
        borrowed = false;
        borrower = "";
    }
    public String toString(){
        return title + " (" + year + ") - " + getStatus();
    }
}
