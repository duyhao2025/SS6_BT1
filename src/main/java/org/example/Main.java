package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.Scanner;

public class Main {

    static Scanner sc = new Scanner(System.in);
    static double[] diem;
    static int n;

    public static void main(String[] args) {

        int choice;

        do {
            System.out.println("\n************** QUẢN LÝ ĐIỂM SINH VIÊN **************");
            System.out.println("1. Nhập danh sách điểm sinh viên");
            System.out.println("2. In danh sách điểm");
            System.out.println("3. Tính điểm trung bình");
            System.out.println("4. Tìm điểm cao nhất và thấp nhất");
            System.out.println("5. Đếm số lượng sinh viên đạt và trượt");
            System.out.println("6. Sắp xếp điểm tăng dần");
            System.out.println("7. Thống kê số lượng sinh viên giỏi và xuất sắc");
            System.out.println("8. Thoát");
            System.out.print("Lựa chọn của bạn: ");

            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    nhapDanhSach();
                    break;
                case 2:
                    inDanhSach();
                    break;
                case 3:
                    tinhDiemTrungBinh();
                    break;
                case 4:
                    timMaxMin();
                    break;
                case 5:
                    demDatTruot();
                    break;
                case 6:
                    sapXepTangDan();
                    break;
                case 7:
                    thongKeGioiXuatSac();
                    break;
                case 8:
                    System.out.println("Đã thoát chương trình.");
                    break;
                default:
                    System.out.println("Lựa chọn không hợp lệ!");
            }

        } while (choice != 8);

    }

    // Nhập danh sách điểm
    static void nhapDanhSach() {
        System.out.print("Nhập số lượng sinh viên: ");
        n = sc.nextInt();

        diem = new double[n];

        for (int i = 0; i < n; i++) {
            do {
                System.out.print("Điểm sinh viên " + (i + 1) + ": ");
                diem[i] = sc.nextDouble();
            } while (diem[i] < 0 || diem[i] > 10);
        }
    }

    // In danh sách
    static void inDanhSach() {
        if (diem == null) {
            System.out.println("Chưa có dữ liệu!");
            return;
        }

        System.out.println("Danh sách điểm:");

        for (int i = 0; i < n; i++) {
            System.out.println("Sinh viên " + (i + 1) + ": " + diem[i]);
        }
    }

    // Tính điểm trung bình
    static void tinhDiemTrungBinh() {

        if (diem == null) {
            System.out.println("Chưa có dữ liệu!");
            return;
        }

        double tong = 0;

        for (double x : diem) {
            tong += x;
        }

        System.out.printf("Điểm trung bình: %.2f\n", tong / n);
    }

    // Tìm max min
    static void timMaxMin() {

        if (diem == null) {
            System.out.println("Chưa có dữ liệu!");
            return;
        }

        double max = diem[0];
        double min = diem[0];

        for (int i = 1; i < n; i++) {

            if (diem[i] > max)
                max = diem[i];

            if (diem[i] < min)
                min = diem[i];
        }

        System.out.println("Điểm cao nhất: " + max);
        System.out.println("Điểm thấp nhất: " + min);
    }

    // Đếm đạt và trượt
    static void demDatTruot() {

        if (diem == null) {
            System.out.println("Chưa có dữ liệu!");
            return;
        }

        int dat = 0;
        int truot = 0;

        for (double x : diem) {

            if (x >= 5)
                dat++;
            else
                truot++;
        }

        System.out.println("Số sinh viên đạt: " + dat);
        System.out.println("Số sinh viên trượt: " + truot);
    }

    // Sắp xếp tăng dần
    static void sapXepTangDan() {

        if (diem == null) {
            System.out.println("Chưa có dữ liệu!");
            return;
        }

        for (int i = 0; i < n - 1; i++) {

            for (int j = i + 1; j < n; j++) {

                if (diem[i] > diem[j]) {

                    double temp = diem[i];
                    diem[i] = diem[j];
                    diem[j] = temp;
                }
            }
        }

        System.out.println("Đã sắp xếp tăng dần.");
        inDanhSach();
    }

    // Thống kê giỏi và xuất sắc
    static void thongKeGioiXuatSac() {

        if (diem == null) {
            System.out.println("Chưa có dữ liệu!");
            return;
        }

        int gioi = 0;
        int xuatSac = 0;

        for (double x : diem) {

            if (x >= 8 && x < 9)
                gioi++;

            if (x >= 9)
                xuatSac++;
        }

        System.out.println("Số sinh viên giỏi: " + gioi);
        System.out.println("Số sinh viên xuất sắc: " + xuatSac);
    }

}