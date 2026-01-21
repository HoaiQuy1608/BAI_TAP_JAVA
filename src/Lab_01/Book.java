package Lab_01;

import java.util.Scanner;

public class Book {
    private int id;
    private String title;
    private String Author;
    private long price;

    public Book(){
    }

    public Book(int id, String title, String Author, long price){
        this.id = id;
        this.title = title;
        this.Author = Author;
        this.price = price;
    }

    public void input(){
        Scanner x = new Scanner(System.in);
        System.out.print("Nhap ma sach: ");
        this.id = Integer.parseInt(x.nextLine());
        System.out.print("Nhap ten sach: ");
        this.title = x.nextLine();
        System.out.print("Nhap ten Tac gia: ");
        this.Author = x.nextLine();
        System.out.print("Nhap gia: ");
        this.price = x.nextLong();
        x.nextLine();
    }

    public void output(){
        String msg = """
                Book: id=%d, title=%s, Author=%s, price=%d""".formatted(id, title, Author, price);
        System.out.println(msg);
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return Author;
    }

    public void setAuthor(String author) {
        Author = author;
    }

    public long getPrice(){
        return price;
    }

    public void setPrice(long price) {
        this.price = price;
    }
}
