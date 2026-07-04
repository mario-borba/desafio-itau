package br.com.itau.desafio.controllers;

import br.com.itau.desafio.dto.TransacaoRequest;
import br.com.itau.desafio.services.TransacaoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/transacao")
@Tag(name = "Transações", description = "Endpoints para gerenciar transações")
public class TransacaoController {

    private TransacaoService transacaoService;

    public TransacaoController(TransacaoService transacaoService) {
        this.transacaoService = transacaoService;
    }

    @Operation(summary = "Cria uma nova transação", description = "Responsável por criar uma nova transação")
    @PostMapping
    public ResponseEntity<Void> criarTransacao(@RequestBody TransacaoRequest request) {
        return transacaoService.criarTransacao(request);
    }

    @Operation(summary = "Deletar transações", description = "Responsável por deletar as transações")
    @DeleteMapping
    public ResponseEntity<Void> deletarTransacoes() {
        return transacaoService.deletarTransacoes();
    }
}
