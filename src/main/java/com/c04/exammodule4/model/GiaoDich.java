package com.c04.exammodule4.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "giao_dich")
public class GiaoDich {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "khach_hang_id", nullable = false)
    private KhachHang khachHang;

    @Column(name = "ma_giao_dich", nullable = false, unique = true, length = 50)
    private String maGiaoDich;

    @Column(name = "ngay_giao_dich", nullable = false)
    private LocalDate ngayGiaoDich;

    @Column(name = "loai_dich_vu", nullable = false)
    private String loaiDichVu;

    @Column(name = "don_gia", nullable = false)
    private Double donGia;

    @Column(name = "dien_tich", nullable = false)
    private Double dienTich;
}
