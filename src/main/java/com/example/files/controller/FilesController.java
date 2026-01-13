package com.example.files.controller;

import com.example.files.dto.FileDto;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@RestController
@RequestMapping("/files")
public class FilesController {
    @PostMapping
    public ResponseEntity<FileDto> uploadFile(@RequestPart("file") MultipartFile file) throws IOException {
        return ResponseEntity.ok(new FileDto(file));
    }
}
