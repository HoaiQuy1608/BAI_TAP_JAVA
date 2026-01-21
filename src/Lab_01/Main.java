package Lab_01;

import java.util.*;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        List<Book> listBook = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);
        String msg = """
                -----------------------------------
                Chương trình quản lý sách
                    1. Thêm một cuốn sách
                    2. Xóa một cuốn sách
                    3. Thay đổi sách
                    4. Xuất thông tin
                    5. Tìm sách Lập trình
                    6. Lấy sách tối đa theo giá
                    7. Tìm kiếm theo tác giả
                    0. Thoát
                -----------------------------------
                Chọn chức năng: """;
        int choice = 0;
        do {
            System.out.print(msg);
            choice = scanner.nextInt();
            switch (choice) {
                case 1 -> {
                    Book newBook = new Book();
                    newBook.input();
                    listBook.add(newBook);
                }
                case 2 -> {
                    System.out.print("Nhập vào mã sách cần xoá: ");
                    int bookId = scanner.nextInt();
                    Book find = listBook.stream().filter(p -> p.getId() == bookId).findFirst().orElseThrow();
                    listBook.remove(find);
                    System.out.print("Đã xoá sách thành công!");
                }
                case 3 -> {
                    System.out.print("Nhập vào mã sách cần điều chỉnh: ");
                    int bookId = scanner.nextInt();
                    Book find = listBook.stream().filter(p -> p.getId() == bookId).findFirst().orElseThrow();
                    System.out.print("Nhập thông tin sách mới: ");
                    find.input();
                    System.out.print("Đã cập nhật sách thành công!");
                }
                case 4 -> {
                    System.out.println("\n Xuất thông tin danh sách: ");
                    listBook.forEach(p-> p.output());
                }
                case 5 -> {
                    List<Book> list5 = listBook.stream()
                            .filter(u -> u.getTitle().toLowerCase().contains("lập trình"))
                            .toList();
                    list5.forEach(Book::output);
                }
                case 6 -> {
                    Book maxPriceBook = listBook.stream()
                            .filter(p -> p.getPrice() == listBook.stream()
                                    .mapToLong(Book::getPrice)
                                    .max()
                                    .orElse(0))
                            .limit(1).
                            findFirst().
                            orElseThrow();
                    System.out.println("Sách có giá cao nhất: ");
                    maxPriceBook.output();
                }
                case 7 -> {
                    scanner.nextLine();
                    System.out.print("Nhập tên tác giả cần tìm: ");
                    String authorName = scanner.nextLine();
                    Set<String> authors = Arrays.stream(authorName.split(","))
                            .map(String::trim)
                            .collect(Collectors.toSet());
                    listBook.stream()
                            .filter(b -> authors.contains(b.getAuthor()))
                            .forEach(Book::output);
                }
                case 0 -> System.out.println("Thoát chương trình.");
                default -> System.out.println("Lựa chọn không hợp lệ. Vui lòng chọn lại.");
            }
        } while (choice != 0);
    }
}
