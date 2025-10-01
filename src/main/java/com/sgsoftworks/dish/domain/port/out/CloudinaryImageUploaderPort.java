package com.sgsoftworks.dish.domain.port.out;

import org.springframework.web.multipart.MultipartFile;

public interface CloudinaryImageUploaderPort {
    String uploadImage(MultipartFile file);
}
