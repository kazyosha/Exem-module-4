package com.c04.exammodule4.controller;

import com.c04.exammodule4.dto.TaoGiaoDichDTO;
import com.c04.exammodule4.model.GiaoDich;
import com.c04.exammodule4.service.GiaoDichService;
import com.c04.exammodule4.service.KhachHangService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin/giao-dich")
public class GiaoDichController {

    private final GiaoDichService giaoDichService;
    private final KhachHangService khachHangService;

    public GiaoDichController(GiaoDichService giaoDichService, KhachHangService khachHangService) {
        this.giaoDichService = giaoDichService;
        this.khachHangService = khachHangService;
    }

    @GetMapping
    public String danhSachGiaoDich(
            @RequestParam(required = false) String loaiDichVu,
            @RequestParam(required = false) String tenKhachHang,
            Model model) {

        model.addAttribute("giaoDichList", giaoDichService.getAllGiaoDich(loaiDichVu, tenKhachHang));
        return "/admin/list-giao-dich";
    }

    @GetMapping("/them-moi")
    public String hienThiForm(Model model) {
        model.addAttribute("giaoDichDTO", new TaoGiaoDichDTO());
        model.addAttribute("khachHangList", khachHangService.findAll());
        return "/admin/create-giao-dich";
    }

    @PostMapping("/save")
    public String luuGiaoDich(@ModelAttribute("giaoDichDTO") TaoGiaoDichDTO dto) {
        giaoDichService.save(dto);
        return "redirect:/admin/giao-dich";
    }

    @GetMapping("/detail/{id}")
    public String chiTietGiaoDich(@PathVariable Long id, Model model) {
        GiaoDich giaoDich = giaoDichService.findById(id);
        model.addAttribute("giaoDich", giaoDich);
        return "/admin/detail-giao-dich";
    }

    @PostMapping("/delete/{id}")
    public String xoaGiaoDich(@PathVariable Long id) {
        giaoDichService.deleteById(id);
        return "redirect:/admin/giao-dich";
    }

}
