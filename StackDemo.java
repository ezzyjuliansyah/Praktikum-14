import java.util.Stack;

public class StackDemo {
    public static void main(String[] args) {

        Book book1 = new Book("1234", "Dasar Pemrograman");
        Book book2 = new Book("7145", "Hafalah Shalat Delisa");
        Book book3 = new Book("3562", "Muhammad Al-Fatih");

        Stack<Book> books = new Stack<>();
        books.push(book1);
        books.push(book2);
        books.push(book3);

        System.out.println("=== peek() ===");
        Book temp = books.peek();

        if (temp != null) {
            System.out.println(temp.toString());
        }

        System.out.println("\n=== pop() ===");
        Book temp2 = books.pop();

        if (temp2 != null) {
            System.out.println(temp2.toString());
        }

        System.out.println("\n=== Looping semua buku di stack ===");
        for (Book book : books) {
            System.out.println(book.toString());
        }

        System.out.println("\n=== Print books langsung ===");
        System.out.println(books);

        System.out.println("\n=== search(book1) ===");
        int position = books.search(book1);
        System.out.println("Posisi book1 dari atas stack: " + position);
    }
}