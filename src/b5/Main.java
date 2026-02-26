package b5;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Scanner;

public class Main {

    static ArrayList<Patient> list = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        while (true) {
            menu();
            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1:
                    addPatient();
                    break;
                case 2:
                    updateDiagnosis();
                    break;
                case 3:
                    dischargePatient();
                    break;
                case 4:
                    sortPatients();
                    break;
                case 5:
                    displayPatients();
                    break;
                case 6:
                    System.out.println("Thoát chương trình");
                    return;
                default:
                    System.out.println("Không hợp lệ");
            }
        }
    }

    static void menu() {
        System.out.println("\n========= MENU =========");
        System.out.println("1. Tiếp nhận bệnh nhân");
        System.out.println("2. Cập nhật chẩn đoán");
        System.out.println("3. Xuất viện");
        System.out.println("4. Sắp xếp danh sách bệnh nhân");
        System.out.println("5. Hiển thị danh sách bệnh nhân");
        System.out.println("6. Thoát");
        System.out.print("Chọn chức năng: ");
    }

    static void addPatient() {
        System.out.print("Nhập ID: ");
        String id = sc.nextLine();

        for (Patient p : list) {
            if (p.getId().equals(id)) {
                System.out.println("ID đã tồn tại");
                return;
            }
        }

        System.out.print("Nhập họ tên: ");
        String name = sc.nextLine();

        System.out.print("Nhập tuổi: ");
        int age = Integer.parseInt(sc.nextLine());

        System.out.print("Nhập chẩn đoán: ");
        String diagnosis = sc.nextLine();

        list.add(new Patient(id, name, age, diagnosis));
        System.out.println("Tiếp nhận thành công");
    }

    static void updateDiagnosis() {
        System.out.print("Nhập ID bệnh nhân cần cập nhật: ");
        String id = sc.nextLine();

        for (Patient p : list) {
            if (p.getId().equals(id)) {
                System.out.print("Nhập chẩn đoán mới: ");
                String newDiagnosis = sc.nextLine();
                p.setDiagnosis(newDiagnosis);
                System.out.println("Cập nhật thành công");
                return;
            }
        }

        System.out.println("Không tìm thấy bệnh nhân");
    }

    static void dischargePatient() {
        System.out.print("Nhập ID bệnh nhân xuất viện: ");
        String id = sc.nextLine();

        for (Patient p : list) {
            if (p.getId().equals(id)) {
                list.remove(p);
                System.out.println("Đã xuất viện");
                return;
            }
        }

        System.out.println("Không tìm thấy bệnh nhân");
    }

    static void sortPatients() {
        Collections.sort(list, new Comparator<Patient>() {
            @Override
            public int compare(Patient p1, Patient p2) {

                if (p2.getAge() != p1.getAge()) {
                    return p2.getAge() - p1.getAge();
                } else {
                    return p1.getFullName().compareToIgnoreCase(p2.getFullName());
                }
            }
        });

        System.out.println("Đã sắp xếp danh sách");
    }

    static void displayPatients() {
        if (list.isEmpty()) {
            System.out.println("Danh sách trống");
            return;
        }

        System.out.println("===== Danh sách bệnh nhân =====");
        for (Patient p : list) {
            System.out.println(p);
        }
    }
}
