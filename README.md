# Library Management System

A robust Java-based desktop application designed to manage library records efficiently. This project offers both a modern Graphical User Interface (GUI) and a comprehensive Text-Based Interface (TBI), demonstrating advanced concepts in Object-Oriented Programming (OOP) and data management.

##  Key Features

* **Choice of Interface:** Seamlessly switch between a Java Swing GUI and a 18-option console-based Text Interface.
* **Complete Book Management:** Add, update, and delete records including ID, Title, Author, and Genre.
* **Borrowing System:** Real-time tracking of book availability with confirmation logic to prevent data conflicts.
* **Advanced Search:** * **Direct Search:** Find books instantly by unique ID.
    * **Keyword Search:** Search across Titles, Authors, or Genres using case-insensitive partial matching.
* **Smart Sorting:** Organize the library collection by ID, Title, Author, or Status using `Comparator`-based sorting algorithms.
* **Data Persistence:** Automatic saving and loading of data via a semicolon-delimited `books.txt` file to ensure records are never lost.
* **Input Validation:** Robust error handling for invalid IDs, empty fields, and duplicate entries.

##  Technical Stack

- **Language:** Java
- **UI Frameworks:** Java Swing (GUI) and Console/Terminal (TBI)
- **Architecture:** Modular design with separation of business logic (`LibraryManager`), data models (`Book`), and interface layers.
- **Testing:** Unit testing implemented using **JUnit 5**.

##  Algorithms & Complexity

| Operation | Algorithm | Time Complexity |
| :--- | :--- | :--- |
| **Sorting** | TimSort (Java Standard) | O(n log n) |
| **Searching** | Linear Search | O(n) |

##  Testing

The project includes a suite of JUnit 5 tests to ensure reliability. These cover:
* **State Management:** Verifying correct transitions between "Available" and "Borrowed" statuses.
* **Search Logic:** Ensuring partial keyword matching returns correct results.
* **Edge Cases:** Testing system behavior when searching for non-existent items or processing empty lists.

##  Getting Started

### Prerequisites
- Java Development Kit (JDK) 11 or higher.
- A terminal or IDE (IntelliJ, Eclipse, or VS Code).

