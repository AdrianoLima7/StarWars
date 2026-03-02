package com.example.starwars.dtos;

import java.util.UUID;

public record TrocaDTO(UUID rebelde1Id,
                       UUID rebelde2Id,
                       InventarioDTO ofertaRebelde1,
                       InventarioDTO ofertaRebelde2) {
}
