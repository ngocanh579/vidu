package com.qlythuetro.controller;

import com.qlythuetro.dao.ThanhToanDAO;
import com.qlythuetro.model.ThanhToan;
import com.qlythuetro.model.ThueTro;
import com.qlythuetro.service.ThueTroService;

import java.io.*;
import java.sql.Date;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.http.*;
import javax.servlet.annotation.*;

@WebServlet(name = "ThueTroServlet", value = "/thueTro")
public class ThueTroServlet extends HttpServlet {
    private ThueTroService service = new ThueTroService();
    private ThanhToanDAO thanhToanDAO = new ThanhToanDAO();


    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        response.setCharacterEncoding("UTF-8");
        response.setContentType("text/html; charset=UTF-8");

        String action = request.getParameter("action");

        if (action == null) {
            action = "";
        }

        switch (action) {
            case "search":
                search(request, response);
                break;

            case "create":
                List<ThanhToan> listTT = thanhToanDAO.findAll();
                request.setAttribute("listThanhToan", listTT);
                request.getRequestDispatcher("view/create.jsp").forward(request, response);
                break;

            default:
                list(request, response);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        response.setCharacterEncoding("UTF-8");
        response.setContentType("text/html; charset=UTF-8");

        String action = request.getParameter("action");

        if (action == null) {
            action = "";
        }

        switch (action) {
            case "create":
                create(request, response);
                break;
            case "delete":
                delete(request, response);
                break;
        }
    }

    // hiển thị list
    private void list(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        List<ThueTro> list = service.findAll();
        List<ThanhToan> listTT = thanhToanDAO.findAll();

        request.setAttribute("list", list);
        request.setAttribute("listThanhToan", listTT);

        request.getRequestDispatcher("view/list.jsp").forward(request, response);
    }

    // tìm kiếm
    private void search(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String keyword = request.getParameter("keyword");

        List<ThueTro> list = service.search(keyword);
        List<ThanhToan> listTT = thanhToanDAO.findAll();

        request.setAttribute("list", list);
        request.setAttribute("listThanhToan", listTT);

        request.getRequestDispatcher("view/search.jsp").forward(request, response);
    }

    // thêm
    private void create(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String ten = request.getParameter("tenNguoiThue");
        String sdt = request.getParameter("soDienThoai");
        String ngay = request.getParameter("ngayThue");
        String ghiChu = request.getParameter("ghiChu");
        String thanhToanStr = request.getParameter("thanhtoan_id");

        // 👉 gọi service validate
        List<String> errors = service.validateInput(
                ten, sdt, ngay, thanhToanStr, ghiChu
        );

        if (!errors.isEmpty()) {
            request.setAttribute("errors", errors);
            request.setAttribute("listThanhToan", thanhToanDAO.findAll());
            request.getRequestDispatcher("view/create.jsp").forward(request, response);
            return;
        }

        // ===== parse an toàn sau khi validate =====
        ThueTro t = new ThueTro();
        t.setTenNguoiThue(ten);
        t.setSoDienThoai(sdt);
        t.setNgayThue(Date.valueOf(ngay));
        t.setThanhToanId(Integer.parseInt(thanhToanStr));
        t.setGhiChu(ghiChu);

        List<String> errors2 = service.insert(t);

        if (!errors2.isEmpty()) {
            request.setAttribute("errors", errors2);
            request.setAttribute("listThanhToan", thanhToanDAO.findAll());
            request.getRequestDispatcher("view/create.jsp").forward(request, response);
            return;
        }
        System.out.println("ERRORS = " + errors);

        response.sendRedirect(request.getContextPath() + "/thueTro");
    }
    // xóa
    private void delete(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        String[] ids = request.getParameterValues("ids");

        if (ids != null) {
            service.delete(ids);
        }

        response.sendRedirect(request.getContextPath() + "/thueTro");
    }
}