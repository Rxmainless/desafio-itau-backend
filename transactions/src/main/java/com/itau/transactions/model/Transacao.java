package com.itau.transactions.model;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Transacao {

    @NotNull(message = "O valor da transação é obrigatório")
    private Double valor;

    @NotNull(message = "A data e hora são obrigatórias")
    private Instant dataHora;
}