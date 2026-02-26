package BTTH;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        CategoryManager categoryManager = new CategoryManager();
        BookManager bookManager = new BookManager();

        int choice;

        do {
            System.out.println("\n===== MENU CHÍNH =====");
            System.out.println("1. Quản lý Danh mục");
            System.out.println("2. Quản lý Sách");
            System.out.println("0. Thoát");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    int catChoice;
                    do {
                        System.out.println("\n--- MENU DANH MỤC ---");
                        System.out.println("1. Thêm");
                        System.out.println("2. Sửa");
                        System.out.println("3. Xóa");
                        System.out.println("4. Hiển thị");
                        System.out.println("0. Quay lại");
                        catChoice = sc.nextInt();

                        switch (catChoice) {
                            case 1:
                                System.out.print("Nhập ID: ");
                                int id = sc.nextInt();
                                sc.nextLine();
                                System.out.print("Nhập tên: ");
                                String name = sc.nextLine();
                                System.out.print("Nhập mô tả: ");
                                String des = sc.nextLine();
                                categoryManager.add(new Category(id, name, des));
                                break;

                            case 2:
                                System.out.print("Nhập ID cần sửa: ");
                                int uid = sc.nextInt();
                                sc.nextLine();
                                System.out.print("Tên mới: ");
                                String newName = sc.nextLine();
                                System.out.print("Mô tả mới: ");
                                String newDes = sc.nextLine();
                                categoryManager.update(new Category(uid, newName, newDes));
                                break;

                            case 3:
                                System.out.print("Nhập ID cần xóa: ");
                                int did = sc.nextInt();
                                categoryManager.delete(did);
                                break;

                            case 4:
                                categoryManager.displayAll();
                                break;
                        }

                    } while (catChoice != 0);
                    break;

                case 2:
                    int bookChoice;
                    do {
                        System.out.println("\n--- MENU SÁCH ---");
                        System.out.println("1. Thêm");
                        System.out.println("2. Sửa");
                        System.out.println("3. Xóa");
                        System.out.println("4. Hiển thị");
                        System.out.println("0. Quay lại");
                        bookChoice = sc.nextInt();

                        switch (bookChoice) {
                            case 1:
                                categoryManager.displayAll();
                                System.out.print("Nhập ID sách: ");
                                int bid = sc.nextInt();
                                sc.nextLine();
                                System.out.print("Nhập tiêu đề: ");
                                String title = sc.nextLine();
                                System.out.print("Nhập tác giả: ");
                                String author = sc.nextLine();
                                System.out.print("Nhập categoryId: ");
                                int cid = sc.nextInt();
                                bookManager.add(new Book(bid, title, author, cid));
                                break;

                            case 4:
                                bookManager.displayAll();
                                break;
                        }

                    } while (bookChoice != 0);
                    break;
            }

        } while (choice != 0);

        System.out.println("Thoát chương trình");
    }
}
