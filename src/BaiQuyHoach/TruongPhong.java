package BaiQuyHoach;

import java.util.*;

public class TruongPhong extends ConNguoi {

    ArrayList<NhanSu> DSNS = new ArrayList<>();

    public void themNS() {
        Scanner kb = new Scanner(System.in);
        int chon = 0;
        do {
            System.out.println("\t-------------------------------");
            System.out.println("0 - Thoát");
            System.out.println("1 - Thêm nhân sự IT");
            System.out.println("2 - Thêm nhân sự MKT");
            System.out.print("Chọn: ");
            chon = kb.nextInt();
            System.out.println("\t-------------------------------");
            kb.nextLine();
            switch (chon) {
                case 0:
                    break;
                case 1:
                    NhanSuIT it = new NhanSuIT();
                    System.out.print("Nhập tên nhân sự: ");
                    it.ten = kb.nextLine();
                    System.out.print("Nhập tuổi nhân sự: ");
                    it.tuoi = kb.nextInt();
                    DSNS.add(it);
                    break;
                case 2:
                    NhanSuMKT mkt = new NhanSuMKT();
                    System.out.print("Nhập tên nhân sự: ");
                    mkt.ten = kb.nextLine();
                    System.out.print("Nhập tuổi nhân sự: ");
                    mkt.tuoi = kb.nextInt();
                    DSNS.add(mkt);
                    break;
                default:
                    System.out.println("Nhập sai nhập lại");
            }
        } while (chon != 0);
    }

    public double tongLuong() {
        int tong = 0;
        for (int i = 0; i < DSNS.size(); i++) {
            tong += DSNS.get(i).tinhLuong();
        }
        return tong;
    }

    public void xuat() {
        super.xuat();
        System.out.println("Có "+ DSNS.size()+" nhân sự");
    }
}
