package com.example.starwars.dtos;

import java.util.UUID;

public record RebeldeResponseDTO(UUID id, String nome, int idade, String genero, LocalizacaoDTO localizacao, InventarioDTO inventario, boolean traidor, int denuncias) {
}
