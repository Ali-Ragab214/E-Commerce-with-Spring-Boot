package com.dailycodework.dream_shops.service.image;

import com.dailycodework.dream_shops.model.Image;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

public interface IImageService {
    Image getImageById(Long id);
    void deleteImageById(Long id);
    Image saveImage(List<MultipartFile>file, Long productId) throws IOException;
    void updateImage(Long id, MultipartFile file) throws IOException;
}
