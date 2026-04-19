/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package BaiQuyHoach;

/**
 *
 * @author adm
 */
public class NhanSuSale extends NhanSu {

    private double hoaHong;

    public double tinhLuong() {
        return lcb * 3 + hoaHong * lcb / 100;
    }
}