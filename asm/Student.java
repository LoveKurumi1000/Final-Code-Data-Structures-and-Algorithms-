/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.asm;

/**
 *
 * @author Kurumi
 */
public class Student {
    String id;
    String name;
    double marks;
    String rank;

    public Student(String id, String name, double marks) {
        this.id = id;
        this.name = name;
        this.marks = marks;
        this.rank = getRank();
    }

    // Xếp loại cơ bản
    public String getRank() {
        if (marks >= 8) return "Gioi";
        else if (marks >= 6.5) return "Kha";
        else if (marks >= 5) return "Trung binh";
        else return "Yeu";
    }

    @Override
    public String toString() {
        return id + " - " + name + " - " + marks + " - " + rank;
    }
}
