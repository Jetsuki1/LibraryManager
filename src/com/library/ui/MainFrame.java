package com.library.ui;

import com.library.model.*;
import com.library.service.Library;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;

public class MainFrame extends JFrame {
    private Library library = new Library();
    private ArrayList<LibraryItem> shownItems = new ArrayList<>();
    private LibraryItem editing = null;

    private JComboBox<String> typeBox = new JComboBox<>(new String[]{"Book", "Magazine"});
    private JTextField titleField = new JTextField(10);
    private JTextField authorField = new JTextField(10);
    private JTextField yearField = new JTextField(5);
    private JComboBox<String> genreBox = new JComboBox<>(new String[]{
            "Fiction", "Non-fiction", "Comedy", "Novel", "Science", "History", "Other"});
    private JTextField issueField = new JTextField(4);

    private DefaultTableModel tableModel;
    private JTable table;

    private JTextField searchField = new JTextField(12);
    private JButton addButton = new JButton("Add");
    private JButton editButton = new JButton("Edit");
    private JButton deleteButton = new JButton("Delete");
    private JButton borrowButton = new JButton("Borrow");
    private JButton returnButton = new JButton("Return");
    private JButton searchButton = new JButton("Search");
    private JButton clearButton = new JButton("Clear");

    public MainFrame() {
        setTitle("Personal Library Manager");
        setSize(1000, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        add(makeFormPanel(), BorderLayout.NORTH);
        add(makeTablePanel(), BorderLayout.CENTER);
        add(makeButtonPanel(), BorderLayout.SOUTH);

        updateFormFields();

        typeBox.addActionListener(e -> updateFormFields());
        addButton.addActionListener(e -> addOrSave());
        editButton.addActionListener(e -> startEdit());
        deleteButton.addActionListener(e -> deleteItem());
        borrowButton.addActionListener(e -> borrowItem());
        returnButton.addActionListener(e -> returnItem());
        searchButton.addActionListener(e -> refreshTable());
        clearButton.addActionListener(e -> clearAll());

        table.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 2) {
                    showDetails();
                }
            }
        });
    }
    private JPanel makeFormPanel() {
        JPanel panel = new JPanel(new FlowLayout());
        panel.add(new JLabel("Type:"));
        panel.add(typeBox);
        panel.add(new JLabel("Title:"));
        panel.add(titleField);
        panel.add(new JLabel("Author:"));
        panel.add(authorField);
        panel.add(new JLabel("Year:"));
        panel.add(yearField);
        panel.add(new JLabel("Genre:"));
        panel.add(genreBox);
        panel.add(new JLabel("Issue #:"));
        panel.add(issueField);
        return panel;
    }
    private JScrollPane makeTablePanel() {
        String[] columns = {"Title", "Author", "Year", "Genre", "Status"};
        tableModel = new DefaultTableModel(columns, 0) {
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        table = new JTable(tableModel);
        return new JScrollPane(table);
    }
    private JPanel makeButtonPanel(){
        JPanel panel = new JPanel(new FlowLayout());
        panel.add(addButton);
        panel.add(editButton);
        panel.add(deleteButton);
        panel.add(borrowButton);
        panel.add(returnButton);
        panel.add(new JLabel("Search:"));
        panel.add(searchField);
        panel.add(searchButton);
        panel.add(clearButton);
        return panel;
    }
    private void updateFormFields(){
        boolean isBook = typeBox.getSelectedItem().equals("Book");
        authorField.setEnabled(isBook);
        genreBox.setEnabled(isBook);
        issueField.setEnabled(!isBook);
    }
    private void refreshTable() {
        shownItems = library.search(searchField.getText().trim());
        tableModel.setRowCount(0);
        for (LibraryItem item : shownItems) {
            if (item instanceof Book) {
                Book book = (Book) item;
                tableModel.addRow(new Object[]{book.getTitle(), book.getAuthor(),
                        book.getYear(), book.getGenre(), book.getStatus()});
            } else {
                tableModel.addRow(new Object[]{item.getTitle(), "-",
                        item.getYear(), "-", item.getStatus()});
            }
        }
    }
    private LibraryItem getSelectedItem() {
        int row = table.getSelectedRow();
        if (row == -1) {
            showError("Please select a row first.");
            return null;
        }
        return shownItems.get(row);
    }
    private int readNumber(String text, String name) {
        try {
            return Integer.parseInt(text.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(name + " must be a whole number.");
        }
    }
    private void addOrSave() {
        try {
            boolean isBook = typeBox.getSelectedItem().equals("Book");
            String title = titleField.getText().trim();
            int year = readNumber(yearField.getText(), "Year");

            if (isBook) {
                String author = authorField.getText().trim();
                String genre = (String) genreBox.getSelectedItem();
                Book book = new Book(title, author, year, genre);
                if (editing == null) {
                    library.add(book);
                } else {
                    Book old = (Book) editing;
                    old.setTitle(title);
                    old.setAuthor(author);
                    old.setYear(year);
                    old.setGenre(genre);
                }
            } else {
                int issue = readNumber(issueField.getText(), "Issue number");
                Magazine magazine = new Magazine(title, year, issue);
                if (editing == null) {
                    library.add(magazine);
                } else {
                    Magazine old = (Magazine) editing;
                    old.setTitle(title);
                    old.setYear(year);
                    old.setIssueNumber(issue);
                }
            }
            clearForm();
            refreshTable();
        } catch (IllegalArgumentException e) {
            showError(e.getMessage());
        }
    }
    private void startEdit() {
        LibraryItem item = getSelectedItem();
        if (item == null) {
            return;
        }
        editing = item;
        titleField.setText(item.getTitle());
        yearField.setText(String.valueOf(item.getYear()));

        if (item instanceof Book) {
            Book book = (Book) item;
            typeBox.setSelectedItem("Book");
            authorField.setText(book.getAuthor());
            genreBox.setSelectedItem(book.getGenre());
        } else if (item instanceof Magazine) {
            Magazine magazine = (Magazine) item;
            typeBox.setSelectedItem("Magazine");
            issueField.setText(String.valueOf(magazine.getIssueNumber()));
        }
        typeBox.setEnabled(false);
        addButton.setText("Save");
    }
    private void deleteItem() {
        LibraryItem item = getSelectedItem();
        if (item == null) {
            return;
        }
        int answer = JOptionPane.showConfirmDialog(this,
                "Delete \"" + item.getTitle() + "\"?", "Confirm delete",
                JOptionPane.YES_NO_OPTION);
        if (answer == JOptionPane.YES_OPTION) {
            library.remove(item);
            clearForm();
            refreshTable();
        }
    }
    private void borrowItem() {
        LibraryItem item = getSelectedItem();
        if (item == null) {
            return;
        }
        if (item.isBorrowed()) {
            showError("This item is already borrowed.");
            return;
        }
        String name = JOptionPane.showInputDialog(this, "Borrower's name:");
        if (name == null) {
            return;
        }
        if (name.trim().isEmpty()) {
            showError("Borrower name cannot be empty.");
            return;
        }
        item.borrow(name.trim());
        refreshTable();
    }
    private void returnItem() {
        LibraryItem item = getSelectedItem();
        if (item == null) {
            return;
        }
        if (!item.isBorrowed()) {
            showError("This item is not borrowed.");
            return;
        }
        item.returnItem();
        refreshTable();
    }
    private void showDetails() {
        LibraryItem item = getSelectedItem();
        if (item != null) {
            JOptionPane.showMessageDialog(this, item.getDetails(), "Details",
                    JOptionPane.INFORMATION_MESSAGE);
        }
    }
    private void clearAll() {
        searchField.setText("");
        clearForm();
        refreshTable();
    }
    private void clearForm() {
        typeBox.setSelectedIndex(0);
        typeBox.setEnabled(true);
        titleField.setText("");
        authorField.setText("");
        yearField.setText("");
        genreBox.setSelectedIndex(0);
        issueField.setText("");
        editing = null;
        addButton.setText("Add");
        updateFormFields();
    }
    private void showError(String message) {
        JOptionPane.showMessageDialog(this, message, "Error", JOptionPane.ERROR_MESSAGE);
    }
}