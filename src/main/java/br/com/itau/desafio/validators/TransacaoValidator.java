package br.com.itau.desafio.validators;

import br.com.itau.desafio.dto.TransacaoRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;

import java.time.OffsetDateTime;
import java.util.Objects;

@Component
public class TransacaoValidator {

    public ResponseEntity<Void> validateTransacao(TransacaoRequest request) {

        OffsetDateTime now = OffsetDateTime.now();

        if (request.dataHora() == null
                || request.dataHora().isAfter(now)
                || request.valor() == null
                || request.valor() < 0.0) {
            return ResponseEntity.status(HttpStatus.UNPROCESSABLE_CONTENT).build();
        }

        return null;
    }
}
