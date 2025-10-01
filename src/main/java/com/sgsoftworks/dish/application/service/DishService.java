package com.sgsoftworks.dish.application.service;

import com.sgsoftworks.category.domain.exceptions.CategoryByIdNotFoundException;
import com.sgsoftworks.category.domain.model.Category;
import com.sgsoftworks.category.domain.port.out.CategoryRepositoryPort;
import com.sgsoftworks.dish.application.dto.*;
import com.sgsoftworks.dish.application.usecases.DishUseCase;
import com.sgsoftworks.dish.application.usecases.UploadImageUseCase;
import com.sgsoftworks.dish.domain.exceptions.DishAlreadyExistsException;
import com.sgsoftworks.dish.domain.exceptions.DishByIdNotFoundException;
import com.sgsoftworks.dish.domain.model.Dish;
import com.sgsoftworks.dish.domain.port.out.CloudinaryImageUploaderPort;
import com.sgsoftworks.dish.domain.port.out.DishRepositoryPort;
import com.sgsoftworks.utils.response.PageResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class DishService implements DishUseCase, UploadImageUseCase {

    private final DishRepositoryPort dishRepositoryPort;
    private final CategoryRepositoryPort categoryRepositoryPort;
    private final CloudinaryImageUploaderPort imageUploader;

    @Override
    public PageResponse<DishDTO> getDishes(DishFilter filter, Pageable pageable) {

        Page<DishDTO> dishDTOS = dishRepositoryPort.getDishes(filter, pageable)
                .map(DishModelMapper::modelToDto);

        return new PageResponse<>(
                dishDTOS.getContent(),
                dishDTOS.getNumber(),
                dishDTOS.getSize(),
                dishDTOS.getTotalElements(),
                dishDTOS.getTotalPages(),
                dishDTOS.isLast()
        );
    }

    @Override
    public DishDTO findById(UUID dishId) {
        return dishRepositoryPort.findById(dishId)
                .map(DishModelMapper::modelToDto)
                .orElseThrow(DishByIdNotFoundException::new);
    }

    @Override
    public DishDTO save(DishRequest request) {

        validateNameAlreadyExists(request.getName());

        Category category = validateExistingCategory(request.getCategoryId());

        Dish dish = DishModelMapper.requestToModel(request);
        dish.setCategory(category);

        Dish saved = dishRepositoryPort.save(dish);

        return DishModelMapper.modelToDto(saved);
    }

    @Override
    public DishDTO update(UUID id, DishRequest request) {

        Dish existingDish = dishRepositoryPort.findById(id)
                .orElseThrow(DishByIdNotFoundException::new);

        validateNameAlreadyExistsForUpdate(request.getName(), id);

        Category category = validateExistingCategory(request.getCategoryId());

        Dish dish = DishModelMapper.requestToModel(request);
        dish.setId(existingDish.getId());
        dish.setCategory(category);

        Dish updated = dishRepositoryPort.save(dish);

        return DishModelMapper.modelToDto(updated);
    }

    private void validateNameAlreadyExists(String name) {
        if (dishRepositoryPort.existsByName(name)) {
            throw new DishAlreadyExistsException(name);
        }
    }

    private void validateNameAlreadyExistsForUpdate(String name, UUID currentDishId) {
        Optional<Dish> dishWithSameName = dishRepositoryPort.findByName(name);

        if (dishWithSameName.isPresent() && !dishWithSameName.get().getId().equals(currentDishId)) {
            throw new DishAlreadyExistsException(name);
        }
    }

    private Category validateExistingCategory(UUID id) {
        return categoryRepositoryPort.findById(id)
                .orElseThrow(CategoryByIdNotFoundException::new);
    }

    @Override
    public DishDTO uploadImage(UUID id, MultipartFile imageFile) {

        Dish dish = dishRepositoryPort.findById(id)
                .orElseThrow(DishByIdNotFoundException::new);

        String imageUrl = imageUploader.uploadImage(imageFile);

        dish.setImageUrl(imageUrl);

        Dish updatedDish = dishRepositoryPort.save(dish);

        return DishModelMapper.modelToDto(updatedDish);
    }
}
