package com.sgsoftworks.dish.application.usecases;

import com.sgsoftworks.dish.application.dto.DishDTO;
import com.sgsoftworks.dish.application.dto.DishFilter;
import com.sgsoftworks.dish.application.dto.DishRequest;
import com.sgsoftworks.utils.response.PageResponse;
import org.springframework.data.domain.Pageable;

import java.util.Optional;
import java.util.UUID;

public interface DishUseCase {

    PageResponse<DishDTO> getDishes(DishFilter filter, Pageable pageable);

    DishDTO findById(UUID dishId);

    DishDTO save(DishRequest request);

    DishDTO update(UUID id, DishRequest request);

}
