package library;

public class Book {
    private String title;
    private int pages;
    private double price;
    private boolean available;

    private static int totalBooks = 0;

    public Book() {
        this.title = "No title";
        this.pages = 10;
        this.price = 0.0;
        this.available = true;
        totalBooks++;
    }

    public Book(String title, int pages, double price, boolean available) {
        this.title = title;
        this.pages = pages;
        this.price = price;
        this.available = available;
        totalBooks++;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        if (!title.isEmpty()) {
            this.title = title;
        } else {
            System.out.println("Title cannot be empty");
        }
    }

    public int getPages() {
        return pages;
    }

    public void setPages(int pages) {
        if (pages > 0) {
            this.pages = pages;
        } else {
            System.out.println("Pages must be greater than 0");
        }
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        if (price >= 0) {
            this.price = price;
        } else {
            System.out.println("Price cannot be negative");
        }
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    public double getDiscountPrice(double percent) {
        if (percent > 0 && percent <= 100) {
            return price - (price * percent / 100.0);
        }
        return price;
    }

    public void borrow() {
        if (available) {
            available = false;
            System.out.println(title + " was borrowed");
        } else {
            System.out.println(title + " is not available right now");
        }
    }

    public static int getTotalBooks() {
        return totalBooks;
    }
}