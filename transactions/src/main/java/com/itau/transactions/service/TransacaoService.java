package com.itau.transactions.service;

import com.itau.transactions.model.Transacao;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.ArrayList;
import java.util.DoubleSummaryStatistics;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Slf4j
@Service
public class TransacaoService {

    private final List<Transacao> transacoes = new ArrayList<>();

    public void adicionarTransacao(Transacao transacao) {
        if (transacao.getValor() < 0) {
            log.error("Transação rejeitada: valor negativo ({})", transacao.getValor());
            throw new IllegalArgumentException("Valor da transação não pode ser negativo.");
        }
        if (transacao.getDataHora().isAfter(Instant.now())) {
            log.error("Transação rejeitada: data futura ({})", transacao.getDataHora());
            throw new IllegalArgumentException("Transação não pode ter data futura.");
        }

        transacoes.add(transacao);
        log.info("Transação adicionada: {}", transacao);
    }

    public List<Transacao> listarTransacoesUltimos60Segundos() {
        Instant limite = Instant.now().minusSeconds(60);
        var ultimas = transacoes.stream()
                .filter(t -> t.getDataHora().isAfter(limite))
                .collect(Collectors.toList());
        log.debug("Listando {} transações dos últimos 60 segundos.", ultimas.size());
        return ultimas;
    }

    public Map<String, Object> calcularEstatisticasUltimos60Segundos() {
        List<Transacao> ultimas = listarTransacoesUltimos60Segundos();

        if (ultimas.isEmpty()) {
            log.info("Nenhuma transação encontrada nos últimos 60 segundos.");
            return Map.of("count", 0, "sum", 0.0, "avg", 0.0, "min", 0.0, "max", 0.0);
        }

        DoubleSummaryStatistics stats = ultimas.stream()
                .collect(Collectors.summarizingDouble(Transacao::getValor));

        log.info("Estatísticas calculadas com sucesso. Total de {} transações.", stats.getCount());
        return Map.of(
                "count", stats.getCount(),
                "sum", stats.getSum(),
                "avg", stats.getAverage(),
                "min", stats.getMin(),
                "max", stats.getMax()
        );
    }

    public void limparTransacoes() {
        transacoes.clear();
        log.warn("Todas as transações foram removidas da memória.");
    }
}
