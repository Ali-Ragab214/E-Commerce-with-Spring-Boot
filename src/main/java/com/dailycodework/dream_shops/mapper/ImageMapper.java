package com.dailycodework.dream_shops.mapper;

import com.dailycodework.dream_shops.dto.ImageDto;
import com.dailycodework.dream_shops.model.Image;

public class ImageMapper {

    public static ImageDto toDto(Image image) {
        return ImageDto.builder()
                .id(image.getId())
                .imageName(image.getFileName())
                .downloadUrl(image.getDownloadUrl())
                .build();
    }
}
