/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package BaiQuyHoach;

/**
 *
 * @author adm
 */
public abstract class ConNguoi {

    protected String ten;
    protected int tuoi;

    public ConNguoi() {
        ten = "";
        tuoi = 0;
    }

    public void xuat() {
        System.out.println("Tên: "+ten);
        System.out.println("Tuổi: "+tuoi);
    }
}
