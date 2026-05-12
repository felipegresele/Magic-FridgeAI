package com.java10x.MagicFridgeAI.dto;

import java.time.LocalDate;

public record ResponseFoodDTO(Long id, String nome, String categoria, Integer quantidade, LocalDate validade) {}
