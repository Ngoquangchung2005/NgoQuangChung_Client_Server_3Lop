package com.example.comon;

import java.io.Serializable;

public class SinhVien implements Serializable {
    private int id;
    private String hoTen;
    private String lop;
    private String ngaySinh;

    public SinhVien() {}

    public SinhVien(int id, String hoTen, String lop, String ngaySinh) {
        this.id = id;
        this.hoTen = hoTen;
        this.lop = lop;
        this.ngaySinh = ngaySinh;
    }

    // Getter – Setter
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getHoTen() { return hoTen; }
    public void setHoTen(String hoTen) { this.hoTen = hoTen; }

    public String getLop() { return lop; }
    public void setLop(String lop) { this.lop = lop; }

    public String getNgaySinh() { return ngaySinh; }
    public void setNgaySinh(String ngaySinh) { this.ngaySinh = ngaySinh; }

    @Override
    public String toString() {
        return id + " - " + hoTen + " - " + lop + " - " + ngaySinh;
    }
}
