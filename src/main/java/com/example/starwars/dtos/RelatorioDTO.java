package com.example.starwars.dtos;

public record RelatorioDTO(double percentualTraidores,
                           double percentualRebeldes,
                           double mediaArmas,
                           double mediaMunicao,
                           double mediaAgua,
                           double mediaComida,
                           int totalPontosPerdidos) {
}
