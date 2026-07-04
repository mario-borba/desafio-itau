package br.com.itau.desafio.controllers;

import br.com.itau.desafio.dto.EstatisticaDTO;
import br.com.itau.desafio.services.TransacaoService;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/estatistica")
@Tag(name = "Estatísticas", description = "Endpoint para consulta de estatísticas")
public class EstatisticaController {

    private final TransacaoService transacaoService;

    public EstatisticaController(TransacaoService transacaoService) {
        this.transacaoService = transacaoService;
    }

    @GetMapping
    public ResponseEntity<EstatisticaDTO> getEstatisticas() {
        return ResponseEntity.ok(transacaoService.getEstatisticas());
    }
}
