package com.java10x.MagicFridgeAI.controller;

import com.java10x.MagicFridgeAI.dto.CreateFoodDTO;
import com.java10x.MagicFridgeAI.dto.ResponseFoodDTO;
import com.java10x.MagicFridgeAI.model.FoodItem;
import com.java10x.MagicFridgeAI.service.FoodService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/food")
public class FoodController {

    private final FoodService foodService;

    public FoodController(FoodService foodService) {
        this.foodService = foodService;
    }

    @GetMapping()
    public ResponseEntity<List<FoodItem>> buscarTodos() {
        List<FoodItem> lista = foodService.getAll();
        return ResponseEntity.status(HttpStatus.ACCEPTED).body(lista);
    }

    @GetMapping()
    public ResponseEntity<ResponseFoodDTO> salvar(@RequestBody CreateFoodDTO dto) {
        ResponseFoodDTO foodCreated = foodService.save(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(foodCreated);
    }

    @DeleteMapping()
    public ResponseEntity<String> deletar(@PathVariable Long id) {
        try {
            foodService.delete(id);
            return ResponseEntity.ok().build();
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("ID " + id + " ,não encontrado!");
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Erro inesperado, tente novamente!");
        }

    }

}
