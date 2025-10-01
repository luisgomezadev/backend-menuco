package com.sgsoftworks.dish.infrastructure.rest.controller;

import com.sgsoftworks.dish.application.dto.DishDTO;
import com.sgsoftworks.dish.application.dto.DishFilter;
import com.sgsoftworks.dish.application.dto.DishRequest;
import com.sgsoftworks.dish.application.usecases.DishUseCase;
import com.sgsoftworks.dish.application.usecases.UploadImageUseCase;
import com.sgsoftworks.utils.response.PageResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/dish")
@RequiredArgsConstructor
@Validated
public class DishController {

    private final DishUseCase dishUseCase;
    private final UploadImageUseCase uploadImageUseCase;

    @GetMapping
    public ResponseEntity<PageResponse<DishDTO>> getDishes(
            @RequestParam(required = false) String name,
            @RequestParam(required = false) String categoryName,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size
    ) {
        DishFilter filter = new DishFilter(name, categoryName);
        return ResponseEntity.ok(dishUseCase.getDishes(
                filter, PageRequest.of(page, size)
        ));
    }

    @GetMapping("/{id}")
    public ResponseEntity<DishDTO> getDishById(@PathVariable UUID id){
        return ResponseEntity.ok(dishUseCase.findById(id));
    }

    @PostMapping
    public ResponseEntity<DishDTO> saveDish(@Valid @RequestBody DishRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(dishUseCase.save(request));
    }

    @PostMapping("/{id}/upload-image")
    public ResponseEntity<DishDTO> uploadDishImage(
            @PathVariable UUID id,
            @RequestParam("file") MultipartFile file
    ) {
        DishDTO updatedDish = uploadImageUseCase.uploadImage(id, file);
        return ResponseEntity.ok(updatedDish);
    }

}
