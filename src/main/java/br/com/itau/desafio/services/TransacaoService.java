package br.com.itau.desafio.services;

import br.com.itau.desafio.dto.EstatisticaDTO;
import br.com.itau.desafio.dto.TransacaoRequest;
import br.com.itau.desafio.entities.Transacao;
import br.com.itau.desafio.validators.TransacaoValidator;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.time.OffsetDateTime;
import java.util.DoubleSummaryStatistics;
import java.util.LinkedList;
import java.util.Queue;

@Service
public class TransacaoService {

    private final TransacaoValidator transacaoValidator;

    private final Queue<Transacao> queue = new LinkedList<>();

    TransacaoService(TransacaoValidator transacaoValidator) {
        this.transacaoValidator = transacaoValidator;
    }

    public ResponseEntity<Void> criarTransacao(TransacaoRequest request) {

        var invalido = transacaoValidator.validateTransacao(request);

        if (invalido != null) return invalido;

        Transacao transacao = getTransacao(request);

        addTransacao(transacao);

        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    public ResponseEntity<Void> deletarTransacoes() {

        clearTransacao();

        return ResponseEntity.ok().build();
    }

    public EstatisticaDTO getEstatisticas() {
        DoubleSummaryStatistics summaryStatistics = queue.stream()
//                .filter(t -> t.getDataHora()
//                        .isAfter(OffsetDateTime.now().minusSeconds(60)))
                .mapToDouble(Transacao::getValor)
                .summaryStatistics();

        return new EstatisticaDTO(summaryStatistics);
    }

    private Transacao getTransacao(TransacaoRequest request) {
        return new Transacao(request);
    }

    private void addTransacao(Transacao transacao) {
        queue.add(transacao);
    }

    private void clearTransacao() {
        queue.clear();
    }
}
