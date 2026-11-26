# Library Management System (Java OOP Assignment)

A simple console-based library system written in Java to practise the core OOP concepts:
classes & objects, encapsulation, inheritance, polymorphism and abstraction.

## Features
- Add books, magazines and DVDs
- View all items in a table / search by title
- Register and view members
- Borrow items (max 3 per member) and return them
- Automatic late-fee calculation that differs per item type
- Library statistics summary

## Class overview
| File | Description |
|------|-------------|
| `Borrowable.java` | Interface – loan period and late-fee rules |
| `LibraryItem.java` | Abstract superclass for all items |
| `Book.java`, `Magazine.java`, `DVD.java` | Subclasses with their own fields and overridden methods |
| `Member.java` | Library member and their borrowed items / fines |
| `Library.java` | Stores items and members, handles borrowing and returning |
| `LibraryApp.java` | Main class – menu and user input (Scanner) |

![Class diagram](docs/class-diagram.png)

## How to run
Requires JDK 11 or newer.

```bash
cd src
javac *.java
java LibraryApp
```
