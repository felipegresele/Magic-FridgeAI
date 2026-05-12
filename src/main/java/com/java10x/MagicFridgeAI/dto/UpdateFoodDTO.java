package com.java10x.MagicFridgeAI.dto;

import java.time.LocalDate;

public record UpdateFoodDTO(String nome, String categoria, Integer quantidade, LocalDate validade) {
}
