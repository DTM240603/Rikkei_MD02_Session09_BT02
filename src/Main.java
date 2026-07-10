public class Main {
    public static void main(String[] args) {
        Book[] listBooks = {
                new Book("Lập trình Java", "Nguyễn Văn A", 250_000),
                new Book("Mạng máy tính", "Nguyễn Văn B", 220_000),
                new Book("Lập trình C#", "Nguyễn Văn C", 300_000)
        };
        System.out.println("---- LIST OF BOOKS ----");
        for (int i = 0; i < listBooks.length; i++) {
            listBooks[i].printInfo();
            System.out.println();
        }
    }
}
