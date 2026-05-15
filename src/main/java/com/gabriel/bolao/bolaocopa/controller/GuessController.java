package com.gabriel.bolao.bolaocopa.controller;

import com.gabriel.bolao.bolaocopa.dto.RankingDTO;
import com.gabriel.bolao.bolaocopa.model.Guess;
import com.gabriel.bolao.bolaocopa.service.GuessService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/palpites")
@Tag(name = "Palpites e Ranking", description = "Operações relacionadas a apostas e classificação geral")
public class GuessController {

    @Autowired
    private GuessService guessService;

    @PostMapping
    @Operation(summary = "Registra um palpite", description = "Vincula um usuário a uma partida com um placar estimado")
    public ResponseEntity<Guess> criarPalpite(@RequestBody Guess palpite) {
        Guess salvo = guessService.salvarPalpite(palpite);
        return ResponseEntity.ok(salvo);
    }

    @GetMapping("/ranking")
    @Operation(summary = "Exibe o Ranking Geral", description = "Retorna a classificação dos usuários ordenada por total de pontos acumulados")
    public ResponseEntity<List<RankingDTO>> verRanking() {
        List<RankingDTO> ranking = guessService.buscarRanking();
        return ResponseEntity.ok(ranking);
    }
}