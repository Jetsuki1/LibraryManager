package com.library.ui;

import com.library.service.Library;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class MainFrame extends JFrame{
    private Library library = new Library();

    private JTextField titleField = new JTextField(12);
    private JTextField authorField = new JTextField(12);
    private JTextField yearField = new JTextField(5);
    private JComboBox<String> genreBox = new JComboBox<>(new String[]{ "Fiction", "Non-fiction", "Comedy", "Novel", "Science", "History", "Other"});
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

    public MainFrame(){
        setTitle("Personal Library Manager");
        setSize(800, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        add(makeFormPanel(), BorderLayout.NORTH);
        add(makeTablePanel(), BorderLayout.CENTER);
        add(makeButtonPanel(), BorderLayout.SOUTH);
    }
    private JPanel makeFormPanel(){
        JPanel panel = new JPanel(new FlowLayout());
        panel.add(new JLabel("Title:"));
        panel.add(titleField);
        panel.add(new JLabel("Author:"));
        panel.add(authorField);
        panel.add(new JLabel("Year:"));
        panel.add(yearField);
        panel.add(new JLabel("Genre:"));
        panel.add(genreBox);
        return panel;
    }
    private JScrollPane makeTablePanel(){
        String[] columns = {"Title", "Author", "Year", "Genre", "Status"};
        tableModel = new DefaultTableModel(columns, 0);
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
}
