package com.example.files.dto;

import lombok.Getter;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.charset.StandardCharsets;

@Getter
public class FileDto {
    private final String name;
    private final String content;

    public FileDto(MultipartFile file) throws IOException {
        this.name = file.getOriginalFilename();
        this.content = new String(file.getBytes(), StandardCharsets.UTF_8);
    }
}
