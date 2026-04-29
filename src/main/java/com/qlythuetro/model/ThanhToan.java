package com.qlythuetro.model;

public class ThanhToan {
    private int id;
    private String tenThanhToan;

    public ThanhToan(int id, String tenThanhToan) {
        this.id = id;
        this.tenThanhToan = tenThanhToan;
    }

    public ThanhToan() {
    }

    public ThanhToan(String tenThanhToan) {
        this.tenThanhToan = tenThanhToan;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTenThanhToan() {
        return tenThanhToan;
    }

    public void setTenThanhToan(String tenThanhToan) {
        this.tenThanhToan = tenThanhToan;
    }

    @Override
    public String toString() {
        return "ThanhToan{" +
                "id=" + id +
                ", tenThanhToan='" + tenThanhToan + '\'' +
                '}';
    }
}
