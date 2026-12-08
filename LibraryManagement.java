import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

class Book {
    int id;
    String title;
    String author;
    boolean available;

    Book(int id, String title, String author) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.available = true;
    }

    void show() {
        String status = available ? "Available" : "Issued";
        System.out.println(id + " | " + title + " | " + author + " | " + status);
    }
}

public class LibraryManagement {
    static ArrayList<Book> list = new ArrayList<Book>();
    static HashMap<Integer, Book> map = new HashMap<Integer, Book>();
    static Scanner sc = new Scanner(System.in);

    static int readNumber(String message) {
        while (true) {
            try {
                System.out.print(message);
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a number");
            }
        }
    }

    static String readText(String message) {
        System.out.print(message);
        return sc.nextLine();
    }

    static void addBook() {
        int id = readNumber("Enter book id: ");
        if (map.containsKey(id)) {
            System.out.println("Book id already exists");
            return;
        }
        String title = readText("Enter title: ");
        String author = readText("Enter author: ");
        Book b = new Book(id, title, author);
        list.add(b);
        map.put(id, b);
        System.out.println("Book added");
    }

    static void deleteBook() {
        int id = readNumber("Enter book id to delete: ");
        Book b = map.get(id);
        if (b == null) {
            System.out.println("Book not found");
            return;
        }
        list.remove(b);
        map.remove(id);
        System.out.println("Book deleted");
    }

    static void searchBook() {
        String key = readText("Enter title or author to search: ").toLowerCase();
        boolean found = false;
        for (int i = 0; i < list.size(); i++) {
            Book b = list.get(i);
            if (b.title.toLowerCase().contains(key) || b.author.toLowerCase().contains(key)) {
                b.show();
                found = true;
            }
        }
        if (!found) {
            System.out.println("No book found");
        }
    }

    static void updateBook() {
        int id = readNumber("Enter book id to update: ");
        Book b = map.get(id);
        if (b == null) {
            System.out.println("Book not found");
            return;
        }
        b.title = readText("Enter new title: ");
        b.author = readText("Enter new author: ");
        String s = readText("Is book available (y/n): ");
        b.available = s.equalsIgnoreCase("y");
        System.out.println("Book updated");
    }

    static void displayBooks() {
        if (list.isEmpty()) {
            System.out.println("No books in library");
            return;
        }
        for (int i = 0; i < list.size(); i++) {
            list.get(i).show();
        }
    }

    public static void main(String[] args) {
        int choice;
        do {
            System.out.println();
            System.out.println("1. Add Book");
            System.out.println("2. Delete Book");
            System.out.println("3. Search Book");
            System.out.println("4. Update Book");
            System.out.println("5. Display All Books");
            System.out.println("6. Exit");
            choice = readNumber("Enter your choice: ");
            switch (choice) {
                case 1:
                    addBook();
                    break;
                case 2:
                    deleteBook();
                    break;
                case 3:
                    searchBook();
                    break;
                case 4:
                    updateBook();
                    break;
                case 5:
                    displayBooks();
                    break;
                case 6:
                    System.out.println("Thank you");
                    break;
                default:
                    System.out.println("Invalid choice");
            }
        } while (choice != 6);
    }
}
