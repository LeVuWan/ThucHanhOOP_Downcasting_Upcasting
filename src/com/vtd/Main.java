package com.vtd;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
	private static final int numberStaff = 5;

	public static void main(String[] args) {
		ArrayList<HocVien> staffs = new ArrayList<>();
		Scanner scanner = new Scanner(System.in);

		while (staffs.size() < numberStaff) {
			if (staffs.size() > 0) {
				System.out.print("Bạn có muốn tiếp tục chương trình (Yes/No): ");
				String answer = scanner.nextLine();
				if (!answer.equalsIgnoreCase("Yes")) {
					break;
				}
			}

			System.out.println("Xin mời nhập thông tin nhân viên:");
			addStaff(staffs, scanner);
		}

		printInfor(staffs);
		scanner.close();
	}

	private static void addStaff(ArrayList<HocVien> staffs, Scanner sc) {
		System.out.println("1. Học viên");
		System.out.println("2. Sinh viên");
		System.out.println("3. Nhân viên thử việc");
		System.out.println("4. Nhân viên chính thức");
		System.out.println("5. Quản lý");
		System.out.println("6. Chuyên viên");
		System.out.print("Bạn chọn chức vụ nào: ");

		int position = sc.nextInt();
		sc.nextLine(); // clear buffer

		HocVien hocVien = null;

		switch (position) {
		case 1 -> hocVien = new HocVien();
		case 2 -> hocVien = new SinhVien();
		case 3 -> hocVien = new NhanVienThuViec();
		case 4 -> hocVien = new NhanVienChinhThuc();
		case 5 -> hocVien = new QuanLy();
		case 6 -> hocVien = new ChuyenVien();
		default -> System.out.println("Vị trí không hợp lệ");
		}

		if (hocVien != null) {
			hocVien.addInfor();
			staffs.add(hocVien);
		}
	}

	private static void printInfor(ArrayList<HocVien> staffs) {
		for (HocVien hocVien : staffs) {
			if (hocVien instanceof HocVien) {
				hocVien.showInfor();
			} else if (hocVien instanceof SinhVien) {
				SinhVien sinhVien = (SinhVien) hocVien;
				sinhVien.showInfor();
			} else if (hocVien instanceof NhanVienThuViec) {
				NhanVienThuViec nhanVienThuViec = (NhanVienThuViec) hocVien;
				nhanVienThuViec.showInfor();
			} else if (hocVien instanceof NhanVienChinhThuc) {
				NhanVienChinhThuc nhanVienChinhThuc = (NhanVienChinhThuc) hocVien;
				nhanVienChinhThuc.showInfor();
			} else if (hocVien instanceof QuanLy) {
				QuanLy quanLy = (QuanLy) hocVien;
				quanLy.showInfor();
			} else if (hocVien instanceof ChuyenVien) {
				ChuyenVien chuyenVien = (ChuyenVien) hocVien;
				chuyenVien.showInfor();
			}
		}
	}
}
