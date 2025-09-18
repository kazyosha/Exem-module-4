package com.c04.exammodule4.service;

import com.c04.exammodule4.dto.GiaoDichDTO;
import com.c04.exammodule4.dto.TaoGiaoDichDTO;
import com.c04.exammodule4.model.GiaoDich;
import com.c04.exammodule4.model.KhachHang;
import com.c04.exammodule4.repository.GiaoDichRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class GiaoDichService {
    private final GiaoDichRepository giaoDichRepository;
    private final KhachHangService khachHangService;

    public GiaoDichService(GiaoDichRepository giaoDichRepository, KhachHangService khachHangService) {
        this.giaoDichRepository = giaoDichRepository;
        this.khachHangService = khachHangService;
    }

    public List<GiaoDichDTO> getAllGiaoDich(String loaiDichVu, String tenKhachHang) {
        return giaoDichRepository
                .search(loaiDichVu, tenKhachHang)
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    private GiaoDichDTO convertToDTO(GiaoDich gd) {
        return new GiaoDichDTO(
                gd.getId(),
                gd.getMaGiaoDich(),
                gd.getKhachHang().getTenKhachHang(),
                gd.getNgayGiaoDich(),
                gd.getLoaiDichVu(),
                gd.getDonGia(),
                gd.getDienTich()
        );
    }

    public void save(TaoGiaoDichDTO dto) {
        KhachHang khachHang = khachHangService.findById(dto.getKhachHangId())
                .orElseThrow(() -> new RuntimeException("Không tìm thấy khách hàng id=" + dto.getKhachHangId()));

        GiaoDich giaoDich = new GiaoDich();
        giaoDich.setId(dto.getId());
        giaoDich.setKhachHang(khachHang);
        giaoDich.setMaGiaoDich(dto.getMaGiaoDich());
        giaoDich.setNgayGiaoDich(dto.getNgayGiaoDich());
        giaoDich.setLoaiDichVu(dto.getLoaiDichVu());
        giaoDich.setDonGia(dto.getDonGia());
        giaoDich.setDienTich(dto.getDienTich());

        giaoDichRepository.save(giaoDich);
    }

    public GiaoDich findById(Long id) {
        return giaoDichRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy giao dịch id=" + id));
    }

    public void deleteById(Long id) {
        giaoDichRepository.deleteById(id);
    }
}
