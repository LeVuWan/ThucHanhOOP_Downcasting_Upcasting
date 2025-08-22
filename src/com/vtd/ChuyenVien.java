package com.vtd;

import java.util.Scanner;

public class ChuyenVien extends NhanVienChinhThuc {
	private String specialty;

	public ChuyenVien(String hoTen, int tuoi, double salary, String specialty) {
        super(hoTen, tuoi, salary);
        this.specialty = specialty;
    }

    public ChuyenVien() {
        super();
    }

	public String getSpecialty() {
		return specialty;
	}

	public void setSpecialty(String specialty) {
		this.specialty = specialty;
	}

	@Override
	public void showInfor() {
		super.showInfor();
		System.out.println("Speaciaty: " + specialty);
	}
	
	@Override
    public HocVien addInfor() {
        super.addInfor();
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập Nhập chuyên môn: ");
        specialty = sc.nextLine();
        return this;
    }
}
