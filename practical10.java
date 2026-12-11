
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

class Book {
    int id;
    String title;
    String author;

    Book(int id, String title, String author) {
        this.id = id;
        this.title = title;
        this.author = author;
    }

    void display() {
        System.out.println("Book ID: " + id);
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("-------------------");
    }
}

public class practical10 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<Book> books = new ArrayList<>();
        HashMap<Integer, Book> bookMap = new HashMap<>();

        int choice;

        do {
            System.out.println("\n--- Library Management System ---");
            System.out.println("1. Add Book");
            System.out.println("2. Delete Book");
            System.out.println("3. Search Book");
            System.out.println("4. Update Book");
            System.out.println("5. Display All Books");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter Book ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    if (bookMap.containsKey(id)) {
                        System.out.println("Book ID already exists.");
                        break;
                    }

                    System.out.print("Enter Book Title: ");
                    String title = sc.nextLine();

                    System.out.print("Enter Author Name: ");
                    String author = sc.nextLine();

                    Book b = new Book(id, title, author);
                    books.add(b);
                    bookMap.put(id, b);

                    System.out.println("Book added successfully.");
                    break;

                case 2:
                    System.out.print("Enter Book ID to delete: ");
                    int deleteId = sc.nextInt();

                    Book deletedBook = bookMap.remove(deleteId);

                    if (deletedBook != null) {
                        books.remove(deletedBook);
                        System.out.println("Book deleted successfully.");
                    } else {
                        System.out.println("Book not found.");
                    }
                    break;

                case 3:
                    System.out.print("Enter Book ID to search: ");
                    int searchId = sc.nextInt();

                    Book foundBook = bookMap.get(searchId);

                    if (foundBook != null) {
                        foundBook.display();
                    } else {
                        System.out.println("Book not found.");
                    }
                    break;

                case 4:
                    System.out.print("Enter Book ID to update: ");
                    int updateId = sc.nextInt();
                    sc.nextLine();

                    Book updateBook = bookMap.get(updateId);

                    if (updateBook != null) {
                        System.out.print("Enter New Title: ");
                        updateBook.title = sc.nextLine();

                        System.out.print("Enter New Author: ");
                        updateBook.author = sc.nextLine();

                        System.out.println("Book updated successfully.");
                    } else {
                        System.out.println("Book not found.");
                    }
                    break;

                case 5:
                    if (books.isEmpty()) {
                        System.out.println("Library is empty.");
                    } else {
                        for (Book book : books) {
                            book.display();
                        }
                    }
                    break;

                case 6:
                    System.out.println("Exiting Library Management System.");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }

        } while (choice != 6);

        sc.close();
    }
}
