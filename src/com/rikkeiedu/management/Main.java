package com.rikkeiedu.management;

import java.util.Scanner;

class Student {
    public static final String SCHOOL_NAME = "Rikkei Academy";

    private static int idCounter = 0;

    private final int id;
    private String fullName;
    private double score;
    private String className;

    public Student(String fullName, double score, String className) {
        this.id = ++idCounter;
        this.fullName = fullName;
        this.score = score;
        this.className = className;
    }

    public void displayInfo() {
        System.out.printf("ID: %-3d | Họ tên: %-15s | Điểm: %-5.1f | Lớp: %-10s | Trường: %s\n",
                id, fullName, score, className, SCHOOL_NAME);
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Student[] students = new Student[100];
        int count = 0;
        int choice;

        do {
            System.out.println("\n===== QUẢN LÝ HỌC SINH - " + Student.SCHOOL_NAME + " =====");
            System.out.println("1. Thêm mới học sinh");
            System.out.println("2. Hiển thị danh sách");
            System.out.println("0. Thoát");
            System.out.print("Lựa chọn của bạn: ");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    if (count < 100) {
                        System.out.print("Nhập họ tên: ");
                        String name = sc.nextLine();
                        System.out.print("Nhập điểm: ");
                        double score = sc.nextDouble();
                        sc.nextLine();
                        System.out.print("Nhập tên lớp: ");
                        String clazz = sc.nextLine();

                        students[count] = new Student(name, score, clazz);
                        count++;
                        System.out.println("=> Thêm học sinh thành công!");
                    } else {
                        System.out.println("Danh sách đã đầy!");
                    }
                    break;

                case 2:
                    if (count == 0) {
                        System.out.println("Danh sách trống!");
                    } else {
                        System.out.println("\n--- DANH SÁCH HỌC SINH ---");
                        for (int i = 0; i < count; i++) {
                            students[i].displayInfo();
                        }
                    }
                    break;

                case 0:
                    System.out.println("Tạm biệt!");
                    break;
                default:
                    System.out.println("Lựa chọn không hợp lệ!");
            }
        } while (choice != 0);
    }
}