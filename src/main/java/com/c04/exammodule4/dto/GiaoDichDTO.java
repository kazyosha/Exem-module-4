package com.c04.exammodule4.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class GiaoDichDTO {
    private Long id;
    private String maGiaoDich;
    private String tenKhachHang;
    private LocalDate ngayGiaoDich;
    private String loaiDichVu;
    private Double donGia;
    private Double dienTich;
}

