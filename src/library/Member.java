package library;

public class Member {
    private String name;
    private int age;
    private int booksTaken;
    private boolean active;

    public Member() {
        this.name = "Guest";
        this.age = 18;
        this.booksTaken = 0;
        this.active = true;
    }

    public Member(String name, int age, int booksTaken, boolean active) {
        this.name = name;
        this.age = age;
        this.booksTaken = booksTaken;
        this.active = active;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        if (age >= 6 && age <= 100) {
            this.age = age;
        } else {
            System.out.println("Invalid age");
        }
    }

    public int getBooksTaken() {
        return booksTaken;
    }

    public void setBooksTaken(int booksTaken) {
        if (booksTaken >= 0) {
            this.booksTaken = booksTaken;
        } else {
            System.out.println("Books count cannot be negative");
        }
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    public boolean canTakeMore() {
        if (active && booksTaken < 5) {
            return true;
        }
        return false;
    }

    public void takeBook() {
        if (canTakeMore()) {
            booksTaken++;
            System.out.println(name + " took a book. Now has: " + booksTaken);
        } else {
            System.out.println(name + " cannot take more books");
        }
    }
}