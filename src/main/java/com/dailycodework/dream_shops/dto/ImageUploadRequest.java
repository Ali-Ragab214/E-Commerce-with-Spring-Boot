package com.dailycodework.dream_shops.dto;

import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public class ImageUploadRequest {
    private List<MultipartFile> files;
    private Long productId;
}
