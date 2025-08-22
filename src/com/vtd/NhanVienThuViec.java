package com.vtd;

import java.util.Scanner;

public class NhanVienThuViec extends HocVien {
	private int probationMonths;

	  public NhanVienThuViec(String hoTen, int tuoi, int probationMonths) {
	        super(hoTen, tuoi);
	        this.probationMonths = probationMonths;
	    }

	    public NhanVienThuViec() {
	        super();
	    }

	public int getProbationMonths() {
		return probationMonths;
	}

	public void setProbationMonths(int probationMonths) {
		this.probationMonths = probationMonths;
	}

	@Override
	public void showInfor() {
		super.showInfor();
		System.out.println("ProbationMonths: " + probationMonths);
	}

	@Override
	public HocVien addInfor() {
		super.addInfor();
		Scanner sc = new Scanner(System.in);
		System.out.print("Nhập số tháng thử việc: ");
		probationMonths = sc.nextInt();
		return this;
	}

}
