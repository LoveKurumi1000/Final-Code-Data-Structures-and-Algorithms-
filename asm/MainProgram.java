/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.asm;
import java.util.Scanner;
/**
 *
 * @author Kurumi
 */
public class MainProgram {
    static Student[] list = new Student[100]; 
    static int count = 0;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice = -1; // Khởi tạo giá trị mặc định

        do {
            System.out.println("\n===== MENU =====");
            System.out.println("1. Add student");
            System.out.println("2. Show list");
            System.out.println("3. Search by ID");
            System.out.println("4. Sort by Marks"); 
            System.out.println("0. Exit");
            System.out.print("Your choice: ");

            try {
                choice = sc.nextInt(); 
            } catch (Exception e) {

                System.out.println("Loi: Ban phai nhap so nguyen!");
                sc.nextLine(); 
                choice = -1;   
                continue;     
            }
            sc.nextLine(); 

            if (choice == 1) addStudent(sc);
            else if (choice == 2) showList();
            else if (choice == 3) searchStudent(sc);
            else if (choice == 4) sortStudents();
            else if (choice == 0) System.out.println("Goodbye!");
            else System.out.println("Invalid choice! Chon tu 0 den 4.");

        } while (choice != 0);
    }

    public static void addStudent(Scanner sc) {
        if (count >= 100) {
            System.out.println("Danh sach day, khong them duoc nua!");
            return;
        }

        System.out.print("Enter ID: ");
        String id = sc.nextLine();

        System.out.print("Enter name: ");
        String name = sc.nextLine();

        double marks = -1;
        boolean nhapDung = false;

        while (nhapDung == false) {
            System.out.print("Enter marks (0-10): ");
            try {
                marks = sc.nextDouble(); 
                if (marks < 0 || marks > 10) {
                    System.out.println("Loi: Diem phai tu 0 den 10!");
                } else {
                    nhapDung = true; 
                }
            } catch (Exception e) {
                System.out.println("Loi: Ban phai nhap so!");
                sc.nextLine();
            }
        }
        sc.nextLine(); 

        list[count] = new Student(id, name, marks);
        count++;

        System.out.println("Added successfully!");
    }

    public static void showList() {
        if (count == 0) {
            System.out.println("Danh sach trong!");
            return;
        }
        System.out.println("\n--- Student List ---");
        for (int i = 0; i < count; i++) {
            System.out.println(list[i]);
        }
    }

    public static void searchStudent(Scanner sc) {
        System.out.print("Enter ID to search: ");
        String id = sc.nextLine();
        boolean found = false;

        for (int i = 0; i < count; i++) {
            if (list[i].id.equalsIgnoreCase(id)) {
                System.out.println("Found: " + list[i]);
                found = true;
                break;
            }
        }
        if (found == false) {
            System.out.println("Khong tim thay sinh vien!");
        }
    }

    public static void sortStudents() {
        if (count == 0) {
            System.out.println("Danh sach trong!");
            return;
        }
        for (int i = 0; i < count - 1; i++) {
            for (int j = 0; j < count - i - 1; j++) {
                if (list[j].marks < list[j + 1].marks) {
                    Student temp = list[j];
                    list[j] = list[j + 1];
                    list[j + 1] = temp;
                }
            }
        }
        System.out.println("Da sap xep theo diem giam dan (Ranking)!");
        showList(); 
    }
}