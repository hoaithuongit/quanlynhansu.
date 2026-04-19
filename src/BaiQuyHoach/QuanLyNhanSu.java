
package BaiQuyHoach;

import java.util.*;
public class QuanLyNhanSu {

    ArrayList<TruongPhong> TP = new ArrayList<>();

    public void menu() {
        Scanner kb = new Scanner(System.in);
        int chon=0;
        
        do {
            System.out.println("\t-------------------------------");
            System.out.println("0 - Thoát");
            System.out.println("1 - Thêm TP");
            System.out.println("2 - TP có trên 5 nhân sự");
            System.out.println("3 - TP có tổng lương nhân sự trên 5000000");
            System.out.print("Chọn: ");
            chon=kb.nextInt();
            System.out.println("\t-------------------------------");
            kb.nextLine();
            switch(chon){
                case 0:
                    break;
                case 1:
                    TruongPhong tp= new TruongPhong();
                    System.out.print("Nhập tên trưởng phòng: ");
                    tp.ten = kb.nextLine();
                    System.out.print("Nhập tuổi trưởng phòng: ");
                    tp.tuoi = kb.nextInt();
                    tp.themNS();
                    TP.add(tp);
                    break;
                case 2:
                    for(int i=0; i<TP.size(); i++){
                        if(TP.get(i).DSNS.size()>5){
                            TP.get(i).xuat();
                        }
                    }
                    break;
                case 3:
                    for(int i=0; i<TP.size(); i++){
                        if(TP.get(i).tongLuong()>5000000){
                          TP.get(i).xuat();
                        }
                    }
                    break;
                default:
                    System.out.println("Nhập sai nhập lại");
            }
        } while (chon!=0);
    }
}