package com.example.starwars.dtos;

public record DenunciaResponseDTO(String mensagem,
                                  String denunciante,
                                  String denunciado,
                                  int totalDenuncias,
                                  boolean virouTraidor) {
}
