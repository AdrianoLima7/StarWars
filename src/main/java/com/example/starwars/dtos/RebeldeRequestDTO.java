package com.example.starwars.dtos;

public record RebeldeRequestDTO(String nome, int idade, String genero, LocalizacaoDTO localizacao, InventarioDTO inventario) {
}
