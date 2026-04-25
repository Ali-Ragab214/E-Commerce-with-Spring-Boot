package com.dailycodework.dream_shops.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ImageDto {
    private Long id;
    private String imageName;
    private String downloadUrl;
}