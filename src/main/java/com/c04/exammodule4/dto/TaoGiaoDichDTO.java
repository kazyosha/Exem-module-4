package com.c04.exammodule4.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

import jakarta.validation.constraints.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TaoGiaoDichDTO {

    private Long id;

    @NotBlank(message = "Mã giao dịch bắt buộc nhập")
    @Pattern(regexp = "^MGD-\\d{4}$", message = "Mã giao dịch phải có định dạng MGD-XXXX (XXXX là số)")
    private String maGiaoDich;

    @NotNull(message = "Khách hàng bắt buộc chọn")
    private Long khachHangId;

    @NotNull(message = "Ngày giao dịch bắt buộc nhập")
    @Future(message = "Ngày giao dịch phải lớn hơn ngày hiện tại")
    private LocalDate ngayGiaoDich;

    @NotBlank(message = "Loại dịch vụ bắt buộc chọn")
    @Pattern(regexp = "Đất|Nhà và đất", message = "Loại dịch vụ chỉ có thể là Đất hoặc Nhà và đất")
    private String loaiDichVu;

    @NotNull(message = "Đơn giá bắt buộc nhập")
    @Min(value = 500001, message = "Đơn giá phải lớn hơn 500.000 VND")
    private Double donGia;

    @NotNull(message = "Diện tích bắt buộc nhập")
    @Min(value = 21, message = "Diện tích phải lớn hơn 20 m2")
    private Double dienTich;
}

