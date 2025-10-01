package com.sgsoftworks.dish.application.usecases;

import com.sgsoftworks.dish.application.dto.DishDTO;
import org.springframework.web.multipart.MultipartFile;

import java.util.UUID;

public interface UploadImageUseCase {
    DishDTO uploadImage(UUID id, MultipartFile imageFile);
}
