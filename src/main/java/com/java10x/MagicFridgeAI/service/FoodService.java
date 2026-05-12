package com.java10x.MagicFridgeAI.service;

import com.java10x.MagicFridgeAI.dto.CreateFoodDTO;
import com.java10x.MagicFridgeAI.dto.ResponseFoodDTO;
import com.java10x.MagicFridgeAI.mapper.FoodMapper;
import com.java10x.MagicFridgeAI.model.FoodItem;
import com.java10x.MagicFridgeAI.repository.FoodRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FoodService {

    private final FoodRepository foodRepository;
    private final FoodMapper foodMapper;

    public FoodService(FoodRepository foodRepository, FoodMapper foodMapper) {
        this.foodRepository = foodRepository;
        this.foodMapper = foodMapper;
    }

    public List<FoodItem> getAll() {
        return foodRepository.findAll();
    }

    public ResponseFoodDTO getFoodId(Long id) {
        FoodItem food = foodRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("ID: " + id + " não encontrado!"));
        return foodMapper.toDTO(food);
    }

    public ResponseFoodDTO save(CreateFoodDTO dto) {
        FoodItem food = foodMapper.toEntity(dto);
        FoodItem foodSaved = foodRepository.save(food);

        return foodMapper.toDTO(foodSaved);
    }

    public void delete(Long id) {
        foodRepository.deleteById(id);
    }

}
