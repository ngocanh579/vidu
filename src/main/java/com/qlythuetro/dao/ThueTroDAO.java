package com.qlythuetro.dao;

import com.qlythuetro.model.ThueTro;
import com.qlythuetro.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class ThueTroDAO {

    // hiển thị
    public List<ThueTro> findAll() {
        List<ThueTro> list = new ArrayList<>();

        String sql = "SELECT t.*, tt.tenthanhtoan " +
                "FROM thuetro t JOIN thanhtoan tt ON t.thanhtoan_id = tt.id";

        try {
            Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                ThueTro t = new ThueTro();
                t.setId(rs.getInt("id"));
                t.setTenNguoiThue(rs.getString("tennguoithue"));
                t.setSoDienThoai(rs.getString("sodienthoai"));
                t.setNgayThue(rs.getDate("ngaythue"));
                t.setGhiChu(rs.getString("ghichu"));
                t.setThanhToanId(rs.getInt("thanhtoan_id"));
                t.setTenThanhToan(rs.getString("tenthanhtoan"));

                list.add(t);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
    // tìm kiếm
    public List<ThueTro> search(String keyword) {
        List<ThueTro> list = new ArrayList<>();

        String sql = "SELECT t.*, tt.tenthanhtoan " +
                "FROM thuetro t JOIN thanhtoan tt ON t.thanhtoan_id = tt.id " +
                "WHERE t.id LIKE ? OR t.tennguoithue LIKE ? OR t.sodienthoai LIKE ?";

        try {
            Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);

            String key = "%" + keyword + "%";

            ps.setString(1, key);
            ps.setString(2, key);
            ps.setString(3, key);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                ThueTro t = new ThueTro();
                t.setId(rs.getInt("id"));
                t.setTenNguoiThue(rs.getString("tennguoithue"));
                t.setSoDienThoai(rs.getString("sodienthoai"));
                t.setNgayThue(rs.getDate("ngaythue"));
                t.setGhiChu(rs.getString("ghichu"));
                t.setThanhToanId(rs.getInt("thanhtoan_id"));
                t.setTenThanhToan(rs.getString("tenthanhtoan"));

                list.add(t);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
    // chèn thêm
    public void insert(ThueTro t) {

        String sql = "INSERT INTO thuetro (tennguoithue, sodienthoai, ngaythue, ghichu, thanhtoan_id) " +
                "VALUES (?, ?, ?, ?, ?)";

        try {
            Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, t.getTenNguoiThue());
            ps.setString(2, t.getSoDienThoai());
            ps.setDate(3, t.getNgayThue());
            ps.setString(4, t.getGhiChu());
            ps.setInt(5, t.getThanhToanId());

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // xóa nhiều
    public void delete(String[] ids) {

        StringBuilder sql = new StringBuilder("DELETE FROM thuetro WHERE id IN (");

        for (int i = 0; i < ids.length; i++) {
            sql.append("?");
            if (i < ids.length - 1) {
                sql.append(",");
            }
        }
        sql.append(")");

        try {
            Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql.toString());

            for (int i = 0; i < ids.length; i++) {
                ps.setInt(i + 1, Integer.parseInt(ids[i]));
            }

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}

