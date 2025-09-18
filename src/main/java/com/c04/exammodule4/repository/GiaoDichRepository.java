package com.c04.exammodule4.repository;

import com.c04.exammodule4.model.GiaoDich;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface GiaoDichRepository extends JpaRepository<GiaoDich, Long> {
    @Query("SELECT g FROM GiaoDich g " +
            "JOIN g.khachHang k " +
            "WHERE (:loaiDichVu IS NULL OR UPPER(g.loaiDichVu) LIKE UPPER(CONCAT('%', :loaiDichVu, '%'))) " +
            "AND (:tenKhachHang IS NULL OR UPPER(k.tenKhachHang) LIKE UPPER(CONCAT('%', :tenKhachHang, '%')))")
    List<GiaoDich> search(@Param("loaiDichVu") String loaiDichVu,
                          @Param("tenKhachHang") String tenKhachHang);

}
