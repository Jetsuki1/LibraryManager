# Personal Library Manager

Name: Jeez Jethro M. Cenita

Section: G7

## Description
This is the desktop app that I have built using Java, it is a Personal Library Manager, it lets a user add, view,
search, edit, borrow/return, and remove books from their collection.

## Features
- View all items in a table (title, author, year, genre, status)
- Add books and magazines with input validation
- Edit and delete the selected item (delete asks for confirmation)
- Search by title or author, and clear the search
- Borrow and return items (asks for the borrower's name)
- Double-click a row to see the item's details

## How to run
1. Open the project in IntelliJ IDEA.
2. Open `src/com/library/Main.java`.
3. Click the green Run button.

## Screenshot
![Screenshot](docs/screenshot.png)

## UML class diagram
![UML](docs/uml.png)

## Reflection
In this project, I used all five OOP principles. For the Abstraction, LibraryItem is an abstract class, it forces every subclass to write its own getDetails(). For Inheritance, Book and Magazine extends LibraryItem,I wrote the code once in LibraryItem, instead of rewriting the same code into both classes. For Encapsulation, the fields are private and to change the year, I have to call setYear(), and nobody can put a year below 1450. For Polymorphism, the code doesn't need to check which type of item it is, Java picks the right getDetails() at run time. Lastly the Interface, Borrowable requires borrow(String name) and returnItem(). LibraryItem implements it and writes those methods.

The hardest part about this project is creating the MainFrame. First of all, no mistakes can be allowed on this file but thankfully there's an extension on this app that help warn you that there's an error. Second, coding it took some time and it was very long and there are changes made along the way because it kept saying that there's an error, if I make an error, it's like adding gas to the fire, the error spreads, not totally spreads but like it just add more errors. The more errors you have, it's really hard to spot and debugging takes some time. For the add button, I was wondering why it wasn't working but I found out it wasn't connected to an ActionListener.

Because of this project, I learned a lot in Java. I also learned that using IntelliJ is not as bad as it seems, it is actually easier to commit here rather than committing in the terminal of VScode. I also learned how to actually use IntelliJ and how to be more clean, like the project is not messy. The most important thing that I learned is how to handle errors and debug it, because one error can cause more errors. Such as when I haven't even finished coding my Book.java and there were already errors from setAuthor and getDetails(), and they went away once it was cleared.