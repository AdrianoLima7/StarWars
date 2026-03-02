package com.example.starwars.controllers;

import com.example.starwars.domain.rebelde.Rebelde;
import com.example.starwars.dtos.*;
import com.example.starwars.service.RebeldeService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/rebeldes")
@RequiredArgsConstructor
public class RebeldeController {

    private final RebeldeService rebeldeService;

    @PostMapping
    public ResponseEntity<RebeldeResponseDTO> criarRebelde(
            @RequestBody RebeldeRequestDTO request) {

        RebeldeResponseDTO response = rebeldeService.criarRebelde(request);

        return ResponseEntity
                .created(URI.create("/rebeldes/" + response.id()))
                .body(response);
    }

    @PutMapping("/{id}/localizacao")
    public ResponseEntity<Void> atualizarLocalizacao(
            @PathVariable UUID id,
            @RequestBody AtualizarLocalizacaoDTO dto
    ) {
        rebeldeService.atualizarLocalizacao(id, dto);
        return ResponseEntity.noContent().build();
    }

    @GetMapping
    public ResponseEntity<List<Rebelde>> listarTodos() {
        return ResponseEntity.ok(rebeldeService.listarTodos());
    }
    // Get http://localhost:8080/rebeldes

    @PostMapping("/{denuncianteId}/denunciar/{denunciadoId}")
    public ResponseEntity<DenunciaResponseDTO> denunciar(
            @PathVariable UUID denuncianteId,
            @PathVariable UUID denunciadoId
    ) {
        DenunciaResponseDTO response = rebeldeService.denunciar(denuncianteId, denunciadoId);
        return ResponseEntity.ok(response);
    }
    //POST http://localhost:8080/rebeldes/{denuncianteId}/denunciar/{denunciadoId}

    @PostMapping("/troca")
    public ResponseEntity<String> trocar(@RequestBody TrocaDTO dto) {
        rebeldeService.trocar(dto);
        return ResponseEntity.ok("Troca realizada com sucesso!");
    }
    // POST http://localhost:8080/rebeldes/troca

    @GetMapping("/relatorio")
    public ResponseEntity<RelatorioDTO> relatorio() {
        return ResponseEntity.ok(rebeldeService.gerarRelatorio());
    }

    // GET http://localhost:8080/rebeldes/relatorio
}