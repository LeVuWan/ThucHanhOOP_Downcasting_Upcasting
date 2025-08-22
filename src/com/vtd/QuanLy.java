package com.vtd;

import java.util.Scanner;

public class QuanLy extends NhanVienChinhThuc {
	private int teamSize;

	public QuanLy(String hoTen, int tuoi, double salary, int teamSize) {
        super(hoTen, tuoi, salary);
        this.teamSize = teamSize;
    }

    public QuanLy() {
        super();
    }

	public int getTeamSize() {
		return teamSize;
	}

	public void setTeamSize(int teamSize) {
		this.teamSize = teamSize;
	}

	@Override
	public void showInfor() {
		super.showInfor();
		System.out.println("Team size: " + teamSize);
	}
	
	@Override
    public HocVien addInfor() {
        super.addInfor();
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập team size: ");
        teamSize = sc.nextInt();
        return this;
    }
}
