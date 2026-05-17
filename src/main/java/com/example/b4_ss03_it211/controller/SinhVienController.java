package com.example.b4_ss03_it211.controller;

import com.example.b4_ss03_it211.model.SinhVien;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Arrays;
import java.util.List;

@RestController
@RequestMapping("/sinhvien")
public class SinhVienController {

    @GetMapping(produces = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE})
    public List<SinhVien> getDanhSachSinhVien() {
        return Arrays.asList(
                new SinhVien("SV001", "Nguyen Van An",   8.5),
                new SinhVien("SV002", "Tran Thi Bich",  7.2),
                new SinhVien("SV003", "Le Hoang Cuong", 9.0),
                new SinhVien("SV004", "Pham Thi Dung",  6.8),
                new SinhVien("SV005", "Hoang Van Em",   7.9)
        );
    }
}

