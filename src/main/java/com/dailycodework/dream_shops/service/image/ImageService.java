package com.dailycodework.dream_shops.service.image;

import com.dailycodework.dream_shops.exceptions.ResourceNotFoundException;
import com.dailycodework.dream_shops.model.Image;
import com.dailycodework.dream_shops.repository.ImageRepository;
import com.dailycodework.dream_shops.repository.IProductRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import javax.sql.rowset.serial.SerialBlob;
import java.io.IOException;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class ImageService implements  IImageService{
    private  final ImageRepository imageRepository;
    private  final IProductRepository productRepository;

    @Override
    public Image getImageById(Long id) {
        return imageRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Image not found"));
    }

    @Override
    public void deleteImageById(Long id) {
        Image image = imageRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Image not found"));
        imageRepository.delete(image);
    }

    @Override
    public Image saveImage(List<MultipartFile> files, Long productId) throws IOException {

        var product = productRepository.findById(productId)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found"));

        List<Image> savedImages = new ArrayList<>();

        for (MultipartFile file : files) {

            Image image = new Image();
            image.setFileName(file.getOriginalFilename());
            image.setFileType(file.getContentType());
            image.setProduct(product);

            try {
                image.setImage(new SerialBlob(file.getBytes()));
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }

            savedImages.add(imageRepository.save(image));
        }

        return savedImages.get(0); // أو ترجع list لو عايز
    }

    @Override
    public void updateImage(Long id, MultipartFile file) throws IOException {

        Image image = imageRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Image not found"));

        image.setFileName(file.getOriginalFilename());
        image.setFileType(file.getContentType());

        try {
            image.setImage(new SerialBlob(file.getBytes()));
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        imageRepository.save(image);
    }
}
