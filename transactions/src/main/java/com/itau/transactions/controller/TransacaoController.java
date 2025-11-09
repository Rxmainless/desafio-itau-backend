package com.itau.transactions.controller;

import com.itau.transactions.model.Transacao;
import com.itau.transactions.service.TransacaoService;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;

@Slf4j
@RestController
@RequestMapping("/transacao")
public class TransacaoController {

    private final TransacaoService service;

    public TransacaoController(TransacaoService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<Void> criarTransacao(@Valid @RequestBody Transacao transacao) {
        log.info("Recebida nova transação: valor={}, dataHora={}", transacao.getValor(), transacao.getDataHora());
        service.adicionarTransacao(transacao);
        log.info("Transação registrada com sucesso às {}", Instant.now());
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @DeleteMapping
    public ResponseEntity<Void> limparTransacoes() {
        log.warn("Solicitação para limpar todas as transações recebida.");
        service.limparTransacoes();
        log.info("Todas as transações foram apagadas às {}", Instant.now());
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/estatistica")
    public ResponseEntity<Object> obterEstatisticas() {
        log.info("Requisição recebida para cálculo de estatísticas.");
        var estatisticas = service.calcularEstatisticasUltimos60Segundos();
        log.info("Estatísticas calculadas: {}", estatisticas);
        return ResponseEntity.ok(estatisticas);
    }
}
