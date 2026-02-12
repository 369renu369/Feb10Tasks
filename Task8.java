import java.util.*;

class Task8 {

    static class BookUnavailableException extends Exception {
        BookUnavailableException(String msg) {
            super(msg);
        }
    }

    static class Book {
        private String title;
        private String author;
        private boolean available = true;

        Book(String t, String a) {
            title = t;
            author = a;
        }

        public String getTitle() { return title; }
        public String getAuthor() { return author; }
        public boolean isAvailable() { return available; }

        public void issue() throws BookUnavailableException {
            if (!available)
                throw new BookUnavailableException(title + " is not available!");
            available = false;
        }

        public void returnBook() {
            available = true;
        }

        public String toString() {
            return title + " by " + author + " | Available: " + available;
        }
    }

    static class Member {
        private String name;

        Member(String name) { this.name = name; }

        public void issueBook(Book b) {
            try {
                b.issue();
                System.out.println(name + " issued " + b.getTitle());
            } catch (BookUnavailableException e) {
                System.out.println(e.getMessage());
            }
        }

        public void returnBook(Book b) {
            b.returnBook();
            System.out.println(name + " returned " + b.getTitle());
        }
    }

    public static void main(String[] args) {

        List<Book> books = new ArrayList<>();
        books.add(new Book("Java", "James"));
        books.add(new Book("Python", "Rossum"));
        books.add(new Book("C++", "Bjarne"));

        Member m1 = new Member("John");

        m1.issueBook(books.get(0));
        m1.issueBook(books.get(0)); 

        m1.returnBook(books.get(0));

        books.sort(Comparator.comparing(Book::getTitle));
        System.out.println("\nSorted by Title:");
        books.forEach(System.out::println);

        books.sort(Comparator.comparing(Book::getAuthor));
        System.out.println("\nSorted by Author:");
        books.forEach(System.out::println);
    }
}

