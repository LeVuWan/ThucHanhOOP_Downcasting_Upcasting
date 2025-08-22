package com.vtd;

import java.util.Scanner;

public class SinhVien extends HocVien {
	private String university;

	public SinhVien(String hoTen, int tuoi, String university) {
        super(hoTen, tuoi);
        this.university = university;
    }

    public SinhVien() {
        super();
    }

	public String getUniversity() {
		return university;
	}

	public void setUniversity(String university) {
		this.university = university;
	}

	@Override
	public void showInfor() {
		super.showInfor();
		System.out.println("University: " + university);
	}

	@Override
	public HocVien addInfor() {
		super.addInfor();
		Scanner sc = new Scanner(System.in);
		System.out.println("Nhập trường đại học: " + university);
		university = sc.nextLine();
		return this;
	}
}
