public class Main {
    public static void main(String[] args) {
        Book book1 = new Book("Thao túng tâm lí", "Phạm Anh Tuấn", 50000);

        System.out.println("Title: " + book1.getTitle() + ", Author: " + book1.getAuthor() + ", Price: " + book1.getPrice());
    }
}
