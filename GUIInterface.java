package com.interfaces;

import com.library.Book;
import com.library.LibraryManager;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.DefaultTableCellRenderer;
import java.awt.*;
import java.io.Serializable;
import java.util.ArrayList;

public class GUIInterface extends JFrame implements Serializable {
    
    private static final long serialVersionUID = 1L;
    
    private LibraryManager manager;
    
    // Table components
    private JTable bookTable;
    private DefaultTableModel tableModel;
    private JLabel statsLabel;
    
    // Theme Colors
    private final Color PRIMARY = new Color(46, 125, 50);
    private final Color SECONDARY = new Color(25, 118, 210);
    private final Color BACKGROUND = new Color(245, 247, 250);
    private final Color BUTTON_TEXT = Color.WHITE;
    private final Color AVAILABLE_COLOR = new Color(76, 175, 80);
    private final Color BORROWED_COLOR = new Color(244, 67, 54);

    public GUIInterface(LibraryManager manager) {
        this.manager = manager;
        
        // Window
        setTitle("Library Management System");
        setSize(1200, 700);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        
        // Main Panel
        JPanel mainPanel = new JPanel(new BorderLayout(15, 15));
        mainPanel.setBackground(BACKGROUND);
        mainPanel.setBorder(new EmptyBorder(15, 15, 15, 15));
        
        // Header
        JPanel headerPanel = createHeaderPanel();
        
        // Create Table
        createBookTable();
        JScrollPane scrollPane = new JScrollPane(bookTable);
        scrollPane.setBorder(BorderFactory.createLineBorder(new Color(220, 220, 220), 1));
        
        // Button Panel
        JPanel buttonPanel = createButtonPanel();
        
        // Add Components
        mainPanel.add(headerPanel, BorderLayout.NORTH);
        mainPanel.add(scrollPane, BorderLayout.CENTER);
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);
        
        setContentPane(mainPanel);
        
        refreshTable();
        setVisible(true);
    }
    
    private JPanel createHeaderPanel() {
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(BACKGROUND);
        
        JLabel title = new JLabel("📚 Library Management System");
        title.setFont(new Font("Segoe UI", Font.BOLD, 28));
        title.setForeground(PRIMARY);
        title.setHorizontalAlignment(SwingConstants.CENTER);
        
        statsLabel = new JLabel();
        statsLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        statsLabel.setForeground(SECONDARY);
        statsLabel.setHorizontalAlignment(SwingConstants.RIGHT);
        
        headerPanel.add(title, BorderLayout.CENTER);
        headerPanel.add(statsLabel, BorderLayout.EAST);
        
        return headerPanel;
    }
    
    private void createBookTable() {
        String[] columns = {"ID", "Title", "Author", "Genre", "Status"};
        tableModel = new DefaultTableModel(columns, 0) {
            private static final long serialVersionUID = 1L;
            
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
            
            @Override
            public Class<?> getColumnClass(int column) {
                if (column == 0) return Integer.class;
                return String.class;
            }
        };
        
        bookTable = new JTable(tableModel);
        bookTable.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        bookTable.setRowHeight(30);
        bookTable.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 14));
        bookTable.getTableHeader().setBackground(PRIMARY);
        bookTable.getTableHeader().setForeground(Color.WHITE);
        bookTable.setSelectionBackground(new Color(187, 222, 251));
        
        // Set custom cell renderer for status column
        bookTable.setDefaultRenderer(Object.class, new StatusCellRenderer());
        
        // Set column widths
        bookTable.getColumnModel().getColumn(0).setPreferredWidth(60);
        bookTable.getColumnModel().getColumn(1).setPreferredWidth(350);
        bookTable.getColumnModel().getColumn(2).setPreferredWidth(200);
        bookTable.getColumnModel().getColumn(3).setPreferredWidth(150);
        bookTable.getColumnModel().getColumn(4).setPreferredWidth(100);
    }
    
    // Custom cell renderer class for status column
    private class StatusCellRenderer extends DefaultTableCellRenderer {
        private static final long serialVersionUID = 1L;
        
        @Override
        public Component getTableCellRendererComponent(JTable table, Object value,
                boolean isSelected, boolean hasFocus, int row, int column) {
            Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
            
            if (column == 4) { // Status column
                String status = (String) value;
                if ("Available".equals(status)) {
                    c.setForeground(AVAILABLE_COLOR);
                    c.setFont(getFont().deriveFont(Font.BOLD));
                } else {
                    c.setForeground(BORROWED_COLOR);
                    c.setFont(getFont().deriveFont(Font.BOLD));
                }
            } else {
                c.setForeground(Color.BLACK);
            }
            
            if (!isSelected) {
                c.setBackground(row % 2 == 0 ? Color.WHITE : new Color(248, 248, 248));
            }
            
            return c;
        }
    }
    
    private JPanel createButtonPanel() {
        JPanel panel = new JPanel(new GridLayout(2, 6, 10, 10));
        panel.setBackground(BACKGROUND);
        panel.setBorder(new EmptyBorder(10, 0, 0, 0));
        
        JButton addBtn = createButton("➕ Add Book", PRIMARY);
        JButton deleteBtn = createButton("🗑 Delete Book", new Color(244, 67, 54));
        JButton searchBtn = createButton("🔍 Search ID", SECONDARY);
        JButton searchTitleBtn = createButton("📖 Search Title", SECONDARY);
        JButton searchAuthorBtn = createButton("✍ Search Author", SECONDARY);
        JButton searchGenreBtn = createButton("🏷 Search Genre", SECONDARY);
        JButton borrowBtn = createButton("📤 Borrow Book", new Color(255, 152, 0));
        JButton returnBtn = createButton("📥 Return Book", new Color(76, 175, 80));
        JButton sortIdBtn = createButton("🔢 Sort by ID", PRIMARY);
        JButton sortTitleBtn = createButton("🔤 Sort by Title", PRIMARY);
        JButton saveBtn = createButton("💾 Save", new Color(103, 58, 183));
        JButton loadBtn = createButton("📂 Load", new Color(103, 58, 183));
        
        panel.add(addBtn);
        panel.add(deleteBtn);
        panel.add(searchBtn);
        panel.add(searchTitleBtn);
        panel.add(searchAuthorBtn);
        panel.add(searchGenreBtn);
        panel.add(borrowBtn);
        panel.add(returnBtn);
        panel.add(sortIdBtn);
        panel.add(sortTitleBtn);
        panel.add(saveBtn);
        panel.add(loadBtn);
        
        // Add Action Listeners
        addBtn.addActionListener(e -> addBook());
        deleteBtn.addActionListener(e -> deleteBook());
        searchBtn.addActionListener(e -> searchById());
        searchTitleBtn.addActionListener(e -> searchByTitle());
        searchAuthorBtn.addActionListener(e -> searchByAuthor());
        searchGenreBtn.addActionListener(e -> searchByGenre());
        borrowBtn.addActionListener(e -> borrowBook());
        returnBtn.addActionListener(e -> returnBook());
        sortIdBtn.addActionListener(e -> { manager.sortById(); refreshTable(); });
        sortTitleBtn.addActionListener(e -> { manager.sortByTitle(); refreshTable(); });
        saveBtn.addActionListener(e -> { manager.saveToFile(); showMessage("Data Saved Successfully!", "Success", JOptionPane.INFORMATION_MESSAGE); });
        loadBtn.addActionListener(e -> { manager.loadFromFile(); refreshTable(); showMessage("Data Loaded Successfully!", "Success", JOptionPane.INFORMATION_MESSAGE); });
        
        return panel;
    }
    
    private JButton createButton(String text, Color color) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btn.setFocusPainted(false);
        btn.setBackground(color);
        btn.setForeground(BUTTON_TEXT);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 15));
        
        btn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btn.setBackground(color.darker());
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                btn.setBackground(color);
            }
        });
        
        return btn;
    }
    
    private void refreshTable() {
        tableModel.setRowCount(0);
        
        for (Book b : manager.books) {
            Object[] row = {
                b.id,
                b.title,
                b.author,
                b.genre,
                b.available ? "Available" : "Borrowed"
            };
            tableModel.addRow(row);
        }
        
        // Update stats
        String stats = String.format("📊 Total: %d  |  ✅ Available: %d  |  ❌ Borrowed: %d",
            manager.getTotalBooks(), manager.getAvailableBooksCount(), manager.getBorrowedBooksCount());
        statsLabel.setText(stats);
    }
    
    private void addBook() {
        try {
            JTextField idField = new JTextField();
            JTextField titleField = new JTextField();
            JTextField authorField = new JTextField();
            JComboBox<String> genreBox = new JComboBox<>(new String[]{"Fiction", "Non-Fiction", "Science", "History", "Other"});
            
            Object[] message = {
                "Book ID:", idField,
                "Title:", titleField,
                "Author:", authorField,
                "Genre:", genreBox
            };
            
            int option = JOptionPane.showConfirmDialog(this, message, "Add New Book", JOptionPane.OK_CANCEL_OPTION);
            
            if (option == JOptionPane.OK_OPTION) {
                int id = Integer.parseInt(idField.getText());
                String title = titleField.getText();
                String author = authorField.getText();
                String genre = (String) genreBox.getSelectedItem();
                
                if (title.trim().isEmpty() || author.trim().isEmpty()) {
                    showMessage("Title and Author cannot be empty!", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                
                boolean success = manager.addBook(new Book(id, title, author, genre, true));
                
                if (success) {
                    showMessage("Book added successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                    refreshTable();
                } else {
                    showMessage("Duplicate ID not allowed!", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        } catch (NumberFormatException ex) {
            showMessage("Please enter a valid numeric ID!", "Error", JOptionPane.ERROR_MESSAGE);
        } catch (Exception ex) {
            showMessage("Error adding book: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void deleteBook() {
        String input = JOptionPane.showInputDialog(this, "Enter Book ID to delete:");
        if (input == null) return;
        
        try {
            int id = Integer.parseInt(input);
            Book book = manager.searchById(id);
            
            if (book != null) {
                int confirm = JOptionPane.showConfirmDialog(this,
                    "Are you sure you want to delete:\n" + book.title + " by " + book.author,
                    "Confirm Delete", JOptionPane.YES_NO_OPTION);
                
                if (confirm == JOptionPane.YES_OPTION) {
                    boolean deleted = manager.deleteBook(id);
                    if (deleted) {
                        showMessage("Book deleted successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                        refreshTable();
                    } else {
                        showMessage("Failed to delete book!", "Error", JOptionPane.ERROR_MESSAGE);
                    }
                }
            } else {
                showMessage("Book not found!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (NumberFormatException e) {
            showMessage("Please enter a valid numeric ID!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void searchById() {
        String input = JOptionPane.showInputDialog(this, "Enter Book ID to search:");
        if (input == null) return;
        
        try {
            int id = Integer.parseInt(input);
            Book book = manager.searchById(id);
            
            if (book != null) {
                // Highlight the row
                for (int i = 0; i < tableModel.getRowCount(); i++) {
                    if ((int) tableModel.getValueAt(i, 0) == id) {
                        bookTable.setRowSelectionInterval(i, i);
                        bookTable.scrollRectToVisible(bookTable.getCellRect(i, 0, true));
                        break;
                    }
                }
                
                showMessage(String.format(
                    "Book Found!\n\nID: %d\nTitle: %s\nAuthor: %s\nGenre: %s\nStatus: %s",
                    book.id, book.title, book.author, book.genre, 
                    book.available ? "Available" : "Borrowed"),
                    "Search Result", JOptionPane.INFORMATION_MESSAGE);
            } else {
                showMessage("Book not found!", "Search Result", JOptionPane.WARNING_MESSAGE);
            }
        } catch (NumberFormatException e) {
            showMessage("Please enter a valid numeric ID!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void searchByTitle() {
        String keyword = JOptionPane.showInputDialog(this, "Enter title keyword:");
        if (keyword == null) return;
        
        ArrayList<Book> results = manager.searchByTitle(keyword);
        displaySearchResults(results, "Title Search Results");
    }
    
    private void searchByAuthor() {
        String keyword = JOptionPane.showInputDialog(this, "Enter author name:");
        if (keyword == null) return;
        
        ArrayList<Book> results = manager.searchByAuthor(keyword);
        displaySearchResults(results, "Author Search Results");
    }
    
    private void searchByGenre() {
        String genre = JOptionPane.showInputDialog(this, "Enter genre:");
        if (genre == null) return;
        
        ArrayList<Book> results = manager.searchByGenre(genre);
        displaySearchResults(results, "Genre Search Results");
    }
    
    private void displaySearchResults(ArrayList<Book> results, String title) {
        if (results.isEmpty()) {
            showMessage("No matching books found!", title, JOptionPane.INFORMATION_MESSAGE);
        } else {
            JDialog resultDialog = new JDialog(this, title, true);
            resultDialog.setSize(900, 500);
            resultDialog.setLocationRelativeTo(this);
            
            String[] columns = {"ID", "Title", "Author", "Genre", "Status"};
            DefaultTableModel resultModel = new DefaultTableModel(columns, 0);
            JTable resultTable = new JTable(resultModel);
            
            for (Book b : results) {
                resultModel.addRow(new Object[]{
                    b.id, b.title, b.author, b.genre,
                    b.available ? "Available" : "Borrowed"
                });
            }
            
            resultDialog.add(new JScrollPane(resultTable));
            resultDialog.setVisible(true);
        }
    }
    
    private void borrowBook() {
        String input = JOptionPane.showInputDialog(this, "Enter Book ID to borrow:");
        if (input == null) return;
        
        try {
            int id = Integer.parseInt(input);
            Book book = manager.searchById(id);
            
            if (book == null) {
                showMessage("Book not found!", "Error", JOptionPane.ERROR_MESSAGE);
            } else if (!book.available) {
                showMessage("Book is already borrowed!", "Error", JOptionPane.ERROR_MESSAGE);
            } else {
                int confirm = JOptionPane.showConfirmDialog(this,
                    "Borrow this book?\n\n" + book.title + " by " + book.author,
                    "Confirm Borrow", JOptionPane.YES_NO_OPTION);
                
                if (confirm == JOptionPane.YES_OPTION) {
                    if (manager.borrowBook(id)) {
                        showMessage("Book borrowed successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                        refreshTable();
                    } else {
                        showMessage("Failed to borrow book!", "Error", JOptionPane.ERROR_MESSAGE);
                    }
                }
            }
        } catch (NumberFormatException e) {
            showMessage("Please enter a valid numeric ID!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void returnBook() {
        String input = JOptionPane.showInputDialog(this, "Enter Book ID to return:");
        if (input == null) return;
        
        try {
            int id = Integer.parseInt(input);
            Book book = manager.searchById(id);
            
            if (book == null) {
                showMessage("Book not found!", "Error", JOptionPane.ERROR_MESSAGE);
            } else if (book.available) {
                showMessage("Book is not borrowed!", "Error", JOptionPane.ERROR_MESSAGE);
            } else {
                int confirm = JOptionPane.showConfirmDialog(this,
                    "Return this book?\n\n" + book.title + " by " + book.author,
                    "Confirm Return", JOptionPane.YES_NO_OPTION);
                
                if (confirm == JOptionPane.YES_OPTION) {
                    if (manager.returnBook(id)) {
                        showMessage("Book returned successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                        refreshTable();
                    } else {
                        showMessage("Failed to return book!", "Error", JOptionPane.ERROR_MESSAGE);
                    }
                }
            }
        } catch (NumberFormatException e) {
            showMessage("Please enter a valid numeric ID!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void showMessage(String message, String title, int type) {
        JOptionPane.showMessageDialog(this, message, title, type);
    }
}