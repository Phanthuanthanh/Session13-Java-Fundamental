package b6;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Scanner;

public class Main {

    static List<Medicine> list = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        while (true) {
            menu();
            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1:
                    addMedicine();
                    break;
                case 2:
                    updateQuantity();
                    break;
                case 3:
                    deleteMedicine();
                    break;
                case 4:
                    printInvoice();
                    break;
                case 5:
                    findCheapMedicine();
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
        System.out.println("\n===== MENU KÊ ĐƠN =====");
        System.out.println("1. Thêm thuốc");
        System.out.println("2. Điều chỉnh số lượng");
        System.out.println("3. Xóa thuốc");
        System.out.println("4. In hóa đơn");
        System.out.println("5. Tìm thuốc giá rẻ (<50.000)");
        System.out.println("6. Thoát");
        System.out.print("Chọn chức năng: ");
    }

    static void addMedicine() {
        System.out.print("Nhập mã thuốc: ");
        String id = sc.nextLine();

        for (Medicine m : list) {
            if (m.getDrugId().equals(id)) {
                System.out.print("Nhập số lượng thêm: ");
                int addQty = Integer.parseInt(sc.nextLine());
                m.setQuantity(m.getQuantity() + addQty);
                System.out.println("Đã cộng thêm số lượng");
                return;
            }
        }

        System.out.print("Nhập tên thuốc: ");
        String name = sc.nextLine();

        System.out.print("Nhập đơn giá: ");
        double price = Double.parseDouble(sc.nextLine());

        System.out.print("Nhập số lượng: ");
        int qty = Integer.parseInt(sc.nextLine());

        list.add(new Medicine(id, name, price, qty));
        System.out.println("Thêm thuốc thành công");
    }

    static void updateQuantity() {
        System.out.print("Nhập mã thuốc: ");
        String id = sc.nextLine();

        for (Medicine m : list) {
            if (m.getDrugId().equals(id)) {
                System.out.print("Nhập số lượng mới: ");
                int newQty = Integer.parseInt(sc.nextLine());

                if (newQty == 0) {
                    list.remove(m);
                    System.out.println("Đã xóa thuốc khỏi đơn");
                } else {
                    m.setQuantity(newQty);
                    System.out.println("Cập nhật số lượng thành công");
                }
                return;
            }
        }

        System.out.println("Không tìm thấy thuốc");
    }

    static void deleteMedicine() {
        System.out.print("Nhập mã thuốc cần xóa: ");
        String id = sc.nextLine();

        Iterator<Medicine> it = list.iterator();
        while (it.hasNext()) {
            Medicine m = it.next();
            if (m.getDrugId().equals(id)) {
                it.remove();
                System.out.println("Đã xóa thuốc");
                return;
            }
        }

        System.out.println("Không tìm thấy thuốc");
    }

    static void printInvoice() {
        if (list.isEmpty()) {
            System.out.println("Đơn thuốc trống");
            return;
        }

        double total = 0;

        System.out.println("\n===== HÓA ĐƠN =====");
        System.out.printf("%-10s %-20s %-10s %-10s %-15s\n",
                "Mã", "Tên", "Đơn giá", "SL", "Thành tiền");

        for (Medicine m : list) {
            double subTotal = m.getTotalPrice();
            total += subTotal;

            System.out.printf("%-10s %-20s %-10.0f %-10d %-15.0f\n",
                    m.getDrugId(),
                    m.getDrugName(),
                    m.getUnitPrice(),
                    m.getQuantity(),
                    subTotal);
        }

        System.out.println("-----------------------------------------------");
        System.out.println("TỔNG TIỀN: " + total + " VNĐ");

        list.clear();
        System.out.println("Đã xóa danh sách để chuẩn bị cho đơn mới");
    }

    static void findCheapMedicine() {
        boolean found = false;

        System.out.println("Thuốc có giá dưới 50.000:");
        for (Medicine m : list) {
            if (m.getUnitPrice() < 50000) {
                System.out.println(m.getDrugId() + " - " + m.getDrugName()
                        + " - " + m.getUnitPrice());
                found = true;
            }
        }

        if (!found) {
            System.out.println("Không có thuốc nào");
        }
    }
}
