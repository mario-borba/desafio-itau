package br.com.itau.desafio.entities;

import br.com.itau.desafio.dto.TransacaoRequest;

import java.time.OffsetDateTime;

public class Transacao {

    private final double valor;
    private final OffsetDateTime dataHora;

    public Transacao(TransacaoRequest request) {
        this.valor = request.valor();
        this.dataHora = request.dataHora();
    }

    public double getValor() {
        return valor;
    }

    public OffsetDateTime getDataHora() {
        return dataHora;
    }
}
