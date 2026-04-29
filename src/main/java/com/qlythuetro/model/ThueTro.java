package com.qlythuetro.model;

import java.sql.Date;

public class ThueTro {
    private int id;
    private String tenNguoiThue;
    private String soDienThoai;
    private Date ngayThue;
    private String ghiChu;
    private int thanhToanId;
    private String tenThanhToan;

    public ThueTro() {
    }

    public ThueTro(String tenNguoiThue, String soDienThoai, Date ngayThue, String ghiChu, int thanhToanId, String tenThanhToan) {
        this.tenNguoiThue = tenNguoiThue;
        this.soDienThoai = soDienThoai;
        this.ngayThue = ngayThue;
        this.ghiChu = ghiChu;
        this.thanhToanId = thanhToanId;
        this.tenThanhToan = tenThanhToan;
    }

    public ThueTro(int id, String tenNguoiThue, String soDienThoai, Date ngayThue, String ghiChu, int thanhToanId, String tenThanhToan) {
        this.id = id;
        this.tenNguoiThue = tenNguoiThue;
        this.soDienThoai = soDienThoai;
        this.ngayThue = ngayThue;
        this.ghiChu = ghiChu;
        this.thanhToanId = thanhToanId;
        this.tenThanhToan = tenThanhToan;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTenNguoiThue() {
        return tenNguoiThue;
    }

    public void setTenNguoiThue(String tenNguoiThue) {
        this.tenNguoiThue = tenNguoiThue;
    }

    public String getSoDienThoai() {
        return soDienThoai;
    }

    public void setSoDienThoai(String soDienThoai) {
        this.soDienThoai = soDienThoai;
    }

    public Date getNgayThue() {
        return ngayThue;
    }

    public void setNgayThue(Date ngayThue) {
        this.ngayThue = ngayThue;
    }

    public String getGhiChu() {
        return ghiChu;
    }

    public void setGhiChu(String ghiChu) {
        this.ghiChu = ghiChu;
    }

    public int getThanhToanId() {
        return thanhToanId;
    }

    public void setThanhToanId(int thanhToanId) {
        this.thanhToanId = thanhToanId;
    }

    public String getTenThanhToan() {
        return tenThanhToan;
    }

    public void setTenThanhToan(String tenThanhToan) {
        this.tenThanhToan = tenThanhToan;
    }

    @Override
    public String toString() {
        return "ThueTro{" +
                "id=" + id +
                ", tenNguoiThue='" + tenNguoiThue + '\'' +
                ", soDienThoai='" + soDienThoai + '\'' +
                ", ngayThue=" + ngayThue +
                ", ghiChu='" + ghiChu + '\'' +
                ", thanhToanId=" + thanhToanId +
                ", tenThanhToan='" + tenThanhToan + '\'' +
                '}';
    }
}
