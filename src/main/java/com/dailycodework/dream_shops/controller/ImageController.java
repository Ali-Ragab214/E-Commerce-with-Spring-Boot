package com.dailycodework.dream_shops.controller;
import com.dailycodework.dream_shops.model.Image;
import com.dailycodework.dream_shops.response.ApiResponse;
import com.dailycodework.dream_shops.service.image.IImageService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import java.io.IOException;
import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("${api.prefix}/images")
public class ImageController {

    private final IImageService imageService;

    // 🔹 Get image by id
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse> getImageById(@PathVariable Long id) {

        Image image = imageService.getImageById(id);

        ApiResponse response = new ApiResponse(
                "Image fetched successfully",
                image,
                true,
                HttpStatus.OK.value()
        );

        return ResponseEntity.ok(response);
    }

    // 🔹 Upload images
    @PostMapping("/upload/{productId}")
    public ResponseEntity<ApiResponse> uploadImages(
            @RequestParam List<MultipartFile> files,
            @PathVariable Long productId) throws IOException {

        Image savedImage = imageService.saveImage(files, productId);

        ApiResponse response = new ApiResponse(
                "Images uploaded successfully",
                savedImage,
                true,
                HttpStatus.CREATED.value()
        );

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    // 🔹 Update image
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse> updateImage(
            @PathVariable Long id,
            @RequestParam MultipartFile file) throws IOException {

        imageService.updateImage(id, file);

        ApiResponse response = new ApiResponse(
                "Image updated successfully",
                null,
                true,
                HttpStatus.OK.value()
        );

        return ResponseEntity.ok(response);
    }

    // 🔹 Delete image
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse> deleteImage(@PathVariable Long id) {

        imageService.deleteImageById(id);

        ApiResponse response = new ApiResponse(
                "Image deleted successfully",
                null,
                true,
                HttpStatus.OK.value()
        );

        return ResponseEntity.ok(response);
    }
}