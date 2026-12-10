package br.com.unipds.javify.historicoreproducao.controller;

import br.com.unipds.javify.historicoreproducao.domain.HistoricoReproducao;
import br.com.unipds.javify.historicoreproducao.domain.HistoricoReproducaoChave;
import br.com.unipds.javify.historicoreproducao.repository.HistoricoReproducaoRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.IntStream;

@RestController
@RequestMapping("/api/v1/analytics/historico")
public class HistoricoReproducaoController {
    private final HistoricoReproducaoRepository historicoReproducaoRepository;
    Logger log = LoggerFactory.getLogger(HistoricoReproducaoController.class);

    public HistoricoReproducaoController(HistoricoReproducaoRepository historicoReproducaoRepository) {
        this.historicoReproducaoRepository = historicoReproducaoRepository;
    }

    @PostMapping("/{usuarioId}/tocar/{faixaId}")
    @ResponseStatus(HttpStatus.ACCEPTED)
    public ResponseEntity<HistoricoReproducao> registrarPlay(
            @PathVariable Long usuarioId,
            @PathVariable String faixaId,
            @RequestParam String nomeFaixa) {

        var id = new HistoricoReproducaoChave(usuarioId, LocalDateTime.now());
        var historicoReproducao = new HistoricoReproducao(id, faixaId, nomeFaixa);
        HistoricoReproducao result = historicoReproducaoRepository.save(historicoReproducao);
        log.info("Registro persistido com sucesso: {}", result);
        return ResponseEntity.created(URI.create("/api/v1/analytics/historico")).body(result);
    }

    @GetMapping("/{usuarioId}")
    public List<HistoricoReproducao> obterHistoricoUsuario(@PathVariable Long usuarioId) {

        throw new UnsupportedOperationException("TODO");
    }

    @PostMapping("/lote/{usuarioId}/{quantidade}")
    public ResponseEntity<Void> cadastrarMassaLote(@PathVariable Long usuarioId, @PathVariable Integer quantidade) {
        long inicio = System.currentTimeMillis();
        log.info(".. Inicio do cadastro de massa em lote: usuarioId={}, quantidade={} ..", usuarioId, quantidade);

        AtomicInteger sucessos = new AtomicInteger(0);
        AtomicInteger erros = new AtomicInteger(0);

        IntStream.range(0, quantidade).parallel().forEach(i -> {
            try {
                // Se a chave aceitar apenas usuarioId + data/hora, evite colisão em paralelo
                // ou adicione um UUID/identificador único conforme o desenho da tabela
                var id = new HistoricoReproducaoChave(usuarioId, LocalDateTime.now().plusSeconds(i));
                var historico = new HistoricoReproducao(
                        id,
                        UUID.randomUUID().toString(),
                        "Música aleatoria %d".formatted(i + 1)
                );
                historicoReproducaoRepository.save(historico);
                sucessos.incrementAndGet();
            } catch (Exception ex) {
                erros.incrementAndGet();
                log.error("Erro ao salvar registro indice={} para usuarioId={}", i, usuarioId, ex);
            }
        });

        log.info(".. Fim do cadastro em {}ms. Sucessos: [{}], Erros: [{}]",
                System.currentTimeMillis() - inicio, sucessos.get(), erros.get());
        return ResponseEntity.noContent().build();
    }

}