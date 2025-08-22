package com.vtd;

import java.util.Scanner;

public class NhanVienChinhThuc extends HocVien{
	protected double salary;

	 public NhanVienChinhThuc(String hoTen, int tuoi, double salary) {
	        super(hoTen, tuoi);
	        this.salary = salary;
	    }

	    public NhanVienChinhThuc() {
	        super();
	    }
	@Override
	public void showInfor() {
		super.showInfor();
        System.out.println("Salary: " + salary);
    }
	
	@Override
    public HocVien addInfor() {
        super.addInfor();
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập lương: ");
        salary = sc.nextDouble();
        return this;
    }
}
