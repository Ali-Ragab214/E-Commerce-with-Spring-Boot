package com.dailycodework.dream_shops.exceptions;

import com.dailycodework.dream_shops.response.ApiResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ApiResponse> handleNotFound(ResourceNotFoundException ex) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(
                new ApiResponse(
                        ex.getMessage(),
                        null,
                        false,
                        404
                )
        );
    }

    @ExceptionHandler(AlreadyExists.class)
    public ResponseEntity<ApiResponse> handleAlreadyExists(AlreadyExists ex) {
        return ResponseEntity.status(HttpStatus.CONFLICT).body(
                new ApiResponse(
                        ex.getMessage(),
                        null,
                        false,
                        409
                )
        );
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiResponse> handleGeneral(Exception ex) {
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(
                new ApiResponse(
                        "Something went wrong",
                        null,
                        false,
                        500
                )
        );
    }
    // لو عايز اعمل نوع اكسيبشن جديد هعمله  واكتب هاندلر ليه هنا

}