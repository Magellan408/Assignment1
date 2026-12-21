package library;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Book b1 = new Book();
        Book b2 = new Book("Dune", 688, 24.5, true);
        Book b3 = new Book("1984", 328, 15.0, false);

        Member m1 = new Member();
        Member m2 = new Member("Nurlan", 19, 2, true);

        Librarian lib = new Librarian("Amina", 6, 240000, true);

        System.out.println("Enter new book info:");
        System.out.print("Title: ");
        String title = sc.nextLine();
        System.out.print("Pages: ");
        int pages = sc.nextInt();
        System.out.print("Price: ");
        double price = sc.nextDouble();
        System.out.print("Available (true/false): ");
        boolean available = sc.nextBoolean();

        Book userBook = new Book(title, pages, price, available);

        System.out.println("\nBefore update:");
        printBook(b1);

        b1.setTitle("The Hobbit");
        b1.setPages(-50);
        b1.setPages(310);
        b1.setPrice(18.0);
        b1.setAvailable(true);

        System.out.println("After update:");
        printBook(b1);

        System.out.println("\nTesting methods:");
        System.out.println(b2.getTitle() + " with 15% discount: " + b2.getDiscountPrice(15));
        b2.borrow();
        b2.borrow();

        System.out.println(m1.getName() + " active: " + m1.isActive());
        System.out.println(m2.getName() + " can take more: " + m2.canTakeMore());
        m2.takeBook();

        System.out.println(lib.getName() + " bonus: " + lib.getBonus());
        lib.increaseSalary(25000);

        System.out.println("\nAll books:");
        Book[] books = {b1, b2, b3, userBook};
        double sum = 0;
        int availableCount = 0;

        for (int i = 0; i < books.length; i++) {
            printBook(books[i]);
            sum += books[i].getPrice();
            if (books[i].isAvailable()) {
                availableCount++;
            }
        }

        System.out.println("Total price: " + sum);
        System.out.println("Available books: " + availableCount);
        System.out.println("Total Book objects created: " + Book.getTotalBooks());

        sc.close();
    }

    public static void printBook(Book b) {
        System.out.println(b.getTitle() + ", " + b.getPages() + " pages, $" + b.getPrice() + ", available: " + b.isAvailable());
    }
}