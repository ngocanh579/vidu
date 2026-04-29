package com.qlythuetro.service;

import com.qlythuetro.dao.ThueTroDAO;
import com.qlythuetro.model.ThueTro;

import java.sql.Date;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class ThueTroService {

    private ThueTroDAO dao = new ThueTroDAO();

    // hiển thị
    public List<ThueTro> findAll() {
        return dao.findAll();
    }

    // tìm kiếm
    public List<ThueTro> search(String keyword) {
        return dao.search(keyword);
    }
    // validate
    public List<String> validateInput(String ten,
                                      String sdt,
                                      String ngay,
                                      String thanhToanStr,
                                      String ghiChu) {

        List<String> errors = new ArrayList<>();

        // ===== TÊN =====
        if (ten == null || ten.trim().isEmpty()) {
            errors.add("Tên không được để trống");
        }

        // ===== SĐT =====
        if (sdt == null || sdt.trim().isEmpty()) {
            errors.add("SĐT không được để trống");
        } else if (!sdt.matches("\\d{9,11}")) {
            errors.add("SĐT phải từ 9-11 số");
        }

        // ===== NGÀY =====
        if (ngay == null || ngay.trim().isEmpty()) {
            errors.add("Ngày thuê không được để trống");
        } else {
            try {
                Date d = Date.valueOf(ngay);
                // chỉ check nhẹ: không được quá xa quá khứ
                if (d.toLocalDate().isBefore(java.time.LocalDate.now().minusYears(1))) {
                    errors.add("Ngày thuê không hợp lệ");
                }
            } catch (Exception e) {
                errors.add("Ngày thuê sai định dạng");
            }
        }

        // ===== THANH TOÁN =====
        if (thanhToanStr == null || thanhToanStr.trim().isEmpty()) {
            errors.add("Phải chọn thanh toán");
        }

        // ===== GHI CHÚ (không bắt buộc) =====
        if (ghiChu != null && ghiChu.length() > 200) {
            errors.add("Ghi chú tối đa 200 ký tự");
        }

        return errors;
    }
    // thêm
    public List<String> insert(ThueTro t) {

        List<String> errors = validateInput(
                t.getTenNguoiThue(),
                t.getSoDienThoai(),
                t.getNgayThue() == null ? null : t.getNgayThue().toString(),
                String.valueOf(t.getThanhToanId()),
                t.getGhiChu()
        );

        if (errors.isEmpty()) {
            dao.insert(t);
        }

        return errors;
    }

    // xóa
    public void delete(String[] ids) {
        dao.delete(ids);
    }
}

