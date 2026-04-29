package com.qlythuetro.dao;

import com.qlythuetro.model.ThanhToan;
import com.qlythuetro.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class ThanhToanDAO {
    public List<ThanhToan> findAll() {
        List<ThanhToan> list = new ArrayList<>();

        String sql = "SELECT * FROM thanhtoan";

        try {
            Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                ThanhToan tt = new ThanhToan();
                tt.setId(rs.getInt("id"));
                tt.setTenThanhToan(rs.getString("tenthanhtoan"));
                list.add(tt);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
}

