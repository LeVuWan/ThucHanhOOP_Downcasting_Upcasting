package com.vtd;

import java.util.Scanner;

class HocVien {
    protected String hoTen;
    protected int tuoi;

    public HocVien() {}

    public HocVien(String hoTen, int tuoi) {
        this.hoTen = hoTen;
        this.tuoi = tuoi;
    }

    public HocVien addInfor() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập họ tên: ");
        hoTen = sc.nextLine();
        System.out.print("Nhập tuổi: ");
        tuoi = Integer.parseInt(sc.nextLine());
        return this;
    }

    public void showInfor() {
        System.out.println("Họ tên" + hoTen);
        System.out.println("Tuổi: " + tuoi);
    }
}

