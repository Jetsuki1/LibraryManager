package com.library.model;

public class Magazine extends LibraryItem{
    private int issueNumber;

    public Magazine(String title, int year, int issueNumber){
        super(title, year);
        setIssueNumber(issueNumber);
    }
    public int getIssueNumber(){
        return issueNumber;
    }
    public void setIssueNumber(int issueNumber){
        if (issueNumber < 1){
            throw new IllegalArgumentException("Issue number must be at least 1");
        }
        this.issueNumber = issueNumber;
    }
    public String getDetails(){
        return "Magazine: " + getTitle() + "\nIssue: " + issueNumber + "\nYear: " + getYear() + "\nStatus: " + getStatus();
    }
    public String toString(){
        return super.toString() + " issue " + issueNumber;
    }
}
