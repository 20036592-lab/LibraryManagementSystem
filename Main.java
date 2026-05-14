package com.interfaces;

import com.library.LibraryManager;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;
import java.util.Scanner;

public class Main {
    
    public static void main(String[] args) {
        LibraryManager manager = new LibraryManager();
        
        // Try to load existing data
        manager.loadFromFile();
        
        String[] options = {"📝 Text Mode (Console)", "🖥 GUI Mode (Graphical)"};
        
        int choice = JOptionPane.showOptionDialog(
                null,
                "Welcome to Library Management System\n\nPlease select the interface mode:",
                "Library Management System",
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.INFORMATION_MESSAGE,
                null,
                options,
                options[0]
        );
        
        if (choice == 0) {
            // Text Mode
            System.out.println("\n📚 Starting Library Management System in TEXT MODE...\n");
            Scanner scanner = new Scanner(System.in);
            TextInterface.run(scanner, manager);
            scanner.close();
        } else if (choice == 1) {
            // GUI Mode
            System.out.println("🎨 Starting Library Management System in GUI MODE...");
            SwingUtilities.invokeLater(() -> new GUIInterface(manager));
        } else {
            System.out.println("👋 Goodbye!");
            System.exit(0);
        }
    }
}