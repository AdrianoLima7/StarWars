package com.example.starwars.service;

import com.example.starwars.domain.inventario.Inventario;
import com.example.starwars.domain.localizacao.Localizacao;
import com.example.starwars.domain.rebelde.Rebelde;
import com.example.starwars.dtos.*;

import com.example.starwars.repositories.RebeldeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class RebeldeService {

    private final RebeldeRepository rebeldeRepository;

    public RebeldeResponseDTO criarRebelde(RebeldeRequestDTO request) {

        // Converter DTO → Entity
        Rebelde rebelde = new Rebelde();
        rebelde.setNome(request.nome());
        rebelde.setIdade(request.idade());
        rebelde.setGenero(request.genero());
        rebelde.setTraidor(false);
        rebelde.setDenuncias(0);

        // Localização
        Localizacao localizacao = new Localizacao();
        localizacao.setNome(request.localizacao().nome());
        localizacao.setLatitude(request.localizacao().latitude());
        localizacao.setLongitude(request.localizacao().longitude());

        rebelde.setLocalizacao(localizacao);

        // Inventário
        Inventario inventario = new Inventario();
        inventario.setArma(request.inventario().arma());
        inventario.setMunicao(request.inventario().municao());
        inventario.setAgua(request.inventario().agua());
        inventario.setComida(request.inventario().comida());

        rebelde.setInventario(inventario);

        // Salvar no banco
        Rebelde salvo = rebeldeRepository.save(rebelde);

        // Converter Entity → ResponseDTO
        return toResponseDTO(salvo);
    }

    private RebeldeResponseDTO toResponseDTO(Rebelde rebelde) {
        return new RebeldeResponseDTO(
                rebelde.getId(),
                rebelde.getNome(),
                rebelde.getIdade(),
                rebelde.getGenero(),
                new LocalizacaoDTO(
                        rebelde.getLocalizacao().getNome(),
                        rebelde.getLocalizacao().getLatitude(),
                        rebelde.getLocalizacao().getLongitude()
                ),
                new InventarioDTO(
                        rebelde.getInventario().getArma(),
                        rebelde.getInventario().getMunicao(),
                        rebelde.getInventario().getAgua(),
                        rebelde.getInventario().getComida()
                ),
                rebelde.isTraidor(),
                rebelde.getDenuncias()
        );
    }

    public void atualizarLocalizacao(UUID id, AtualizarLocalizacaoDTO dto) {
        Rebelde rebelde = rebeldeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Rebelde não encontrado"));

        Localizacao novaLocalizacao = new Localizacao(
                dto.nome(),
                dto.latitude(),
                dto.longitude()
        );

        rebelde.setLocalizacao(novaLocalizacao);

        rebeldeRepository.save(rebelde);
    }

    public List<Rebelde> listarTodos() {
        return rebeldeRepository.findAll();
    }

    public DenunciaResponseDTO denunciar(UUID denuncianteId, UUID denunciadoId) {

        if (denuncianteId.equals(denunciadoId)) {
            throw new RuntimeException("Rebelde não pode denunciar a si mesmo");
        }

        Rebelde denunciante = rebeldeRepository.findById(denuncianteId)
                .orElseThrow(() -> new RuntimeException("Denunciante não encontrado"));

        Rebelde denunciado = rebeldeRepository.findById(denunciadoId)
                .orElseThrow(() -> new RuntimeException("Denunciado não encontrado"));

        if (denunciante.isTraidor()) {
            throw new RuntimeException("Traidor não pode denunciar");
        }

        if (denunciado.isTraidor()) {
            throw new RuntimeException("Rebelde já é traidor");
        }

        denunciado.setDenuncias(denunciado.getDenuncias() + 1);

        if (denunciado.getDenuncias() >= 3) {
            denunciado.setTraidor(true);
        }

        rebeldeRepository.save(denunciado);

        return new DenunciaResponseDTO(
                "Denúncia realizada com sucesso!",
                denunciante.getNome(),
                denunciado.getNome(),
                denunciado.getDenuncias(),
                denunciado.isTraidor()
        );
    }

    public void trocar(TrocaDTO dto) {

        Rebelde r1 = rebeldeRepository.findById(dto.rebelde1Id())
                .orElseThrow(() -> new RuntimeException("Rebelde 1 não encontrado"));

        Rebelde r2 = rebeldeRepository.findById(dto.rebelde2Id())
                .orElseThrow(() -> new RuntimeException("Rebelde 2 não encontrado"));

        if (r1.isTraidor() || r2.isTraidor()) {
            throw new RuntimeException("Traidores não podem realizar trocas");
        }

        int pontosR1 = calcularPontos(dto.ofertaRebelde1());
        int pontosR2 = calcularPontos(dto.ofertaRebelde2());

        if (pontosR1 != pontosR2) {
            throw new RuntimeException("Troca inválida: pontos diferentes");
        }

        validarInventario(r1.getInventario(), dto.ofertaRebelde1());
        validarInventario(r2.getInventario(), dto.ofertaRebelde2());

        // Remove itens
        removerItens(r1.getInventario(), dto.ofertaRebelde1());
        removerItens(r2.getInventario(), dto.ofertaRebelde2());

        // Adiciona itens
        adicionarItens(r1.getInventario(), dto.ofertaRebelde2());
        adicionarItens(r2.getInventario(), dto.ofertaRebelde1());

        rebeldeRepository.save(r1);
        rebeldeRepository.save(r2);
    }

    private int calcularPontos(InventarioDTO inv) {
        return inv.arma() * 4
                + inv.municao() * 3
                + inv.agua() * 2
                + inv.comida() * 1;
    }

    private void validarInventario(Inventario inventario, InventarioDTO oferta) {

        if (inventario.getArma() < oferta.arma()
                || inventario.getMunicao() < oferta.municao()
                || inventario.getAgua() < oferta.agua()
                || inventario.getComida() < oferta.comida()) {

            throw new RuntimeException("Inventário insuficiente para troca");
        }
    }

    private void removerItens(Inventario inventario, InventarioDTO oferta) {
        inventario.setArma(inventario.getArma() - oferta.arma());
        inventario.setMunicao(inventario.getMunicao() - oferta.municao());
        inventario.setAgua(inventario.getAgua() - oferta.agua());
        inventario.setComida(inventario.getComida() - oferta.comida());
    }

    private void adicionarItens(Inventario inventario, InventarioDTO oferta) {
        inventario.setArma(inventario.getArma() + oferta.arma());
        inventario.setMunicao(inventario.getMunicao() + oferta.municao());
        inventario.setAgua(inventario.getAgua() + oferta.agua());
        inventario.setComida(inventario.getComida() + oferta.comida());
    }

    public RelatorioDTO gerarRelatorio() {

        List<Rebelde> rebeldes = rebeldeRepository.findAll();

        int total = rebeldes.size();

        if (total == 0) {
            throw new RuntimeException("Nenhum rebelde cadastrado");
        }

        long totalTraidores = rebeldes.stream()
                .filter(Rebelde::isTraidor)
                .count();

        long totalRebeldes = total - totalTraidores;

        double percentualTraidores = (totalTraidores * 100.0) / total;
        double percentualRebeldes = (totalRebeldes * 100.0) / total;

        double mediaArmas = rebeldes.stream()
                .mapToInt(r -> r.getInventario().getArma())
                .average().orElse(0);

        double mediaMunicao = rebeldes.stream()
                .mapToInt(r -> r.getInventario().getMunicao())
                .average().orElse(0);

        double mediaAgua = rebeldes.stream()
                .mapToInt(r -> r.getInventario().getAgua())
                .average().orElse(0);

        double mediaComida = rebeldes.stream()
                .mapToInt(r -> r.getInventario().getComida())
                .average().orElse(0);

        int totalPontosPerdidos = rebeldes.stream()
                .filter(Rebelde::isTraidor)
                .mapToInt(r -> calcularPontosInventario(r.getInventario()))
                .sum();

        return new RelatorioDTO(
                percentualTraidores,
                percentualRebeldes,
                mediaArmas,
                mediaMunicao,
                mediaAgua,
                mediaComida,
                totalPontosPerdidos
        );
    }

    private int calcularPontosInventario(Inventario inv) {
        return inv.getArma() * 4
                + inv.getMunicao() * 3
                + inv.getAgua() * 2
                + inv.getComida() * 1;
    }
}
