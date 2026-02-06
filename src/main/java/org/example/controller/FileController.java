package org.example.controller;

import org.example.service.S3PresignService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/files")
public class FileController {

    private final S3PresignService s3Service;

    public FileController(S3PresignService s3Service) {
        this.s3Service = s3Service;
    }

    // เปิดดูไฟล์ (เช่น PDF)
    @GetMapping("/view")
    public ResponseEntity<String> view(@RequestParam("key") String key) {
        String url = s3Service.generateViewUrl(key);
        return ResponseEntity.ok(url);
    }

    // ปุ่มกดดาวน์โหลด
    @GetMapping("/download")
    public ResponseEntity<String> download(
            @RequestParam("key") String key,
            @RequestParam("filename") String filename
    ) {
        String url = s3Service.generateDownloadUrl(key, filename);
        return ResponseEntity.ok(url);
    }
}
