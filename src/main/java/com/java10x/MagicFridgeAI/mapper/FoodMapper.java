package com.java10x.MagicFridgeAI.mapper;

import com.java10x.MagicFridgeAI.dto.CreateFoodDTO;
import com.java10x.MagicFridgeAI.dto.ResponseFoodDTO;
import com.java10x.MagicFridgeAI.model.FoodItem;
import org.springframework.stereotype.Component;

@Component
public class FoodMapper {

    public FoodItem toEntity (CreateFoodDTO dto) {
        return FoodItem.builder()
                .nome(dto.nome())
                .categoria(dto.categoria())
                .quantidade(dto.quantidade())
                .validade(dto.validade())
                .build();
    }

    public ResponseFoodDTO toDTO(FoodItem foodItem) {
        return new ResponseFoodDTO(
                foodItem.getId(),
                foodItem.getNome(),
                foodItem.getCategoria(),
                foodItem.getQuantidade(),
                foodItem.getValidade());
    }

}
