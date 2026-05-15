package com.gabriel.bolao.bolaocopa.service;

import com.gabriel.bolao.bolaocopa.dto.RankingDTO;
import com.gabriel.bolao.bolaocopa.exception.ResourceNotFoundException;
import com.gabriel.bolao.bolaocopa.model.Guess;
import com.gabriel.bolao.bolaocopa.model.Match;
import com.gabriel.bolao.bolaocopa.repository.GuessRepository;
import com.gabriel.bolao.bolaocopa.repository.MatchRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GuessService {

    @Autowired
    private GuessRepository guessRepository;

    @Autowired
    private MatchRepository matchRepository;

    // Método para salvar um palpite novo
    public Guess salvarPalpite(Guess guess) {
        return guessRepository.save(guess);
    }

    // A lógica de pontuação
    public Integer calcularPontuacao(Guess palpite, Match resultadoOficial) {
        int golsRealA = resultadoOficial.getTeamAGoals();
        int golsRealB = resultadoOficial.getTeamBGoals();

        int apostaA = palpite.getGuessedTeamAGoals();
        int apostaB = palpite.getGuessedTeamBGoals();

        // 1. Acertou o placar exato (10 pts)
        if (apostaA == golsRealA && apostaB == golsRealB) {
            return 10;
        }

        // 2. Acertou o empate (7 pts)
        if (golsRealA == golsRealB && apostaA == apostaB) {
            return 7;
        }

        // 3. Acertou o vencedor (5 pts)
        boolean venceuTimeA = (golsRealA > golsRealB) && (apostaA > apostaB);
        boolean venceuTimeB = (golsRealB > golsRealA) && (apostaB > apostaA);

        if (venceuTimeA || venceuTimeB) {
            return 5;
        }

        // 4. Errou tudo (0 pts)
        return 0;
    }

    // O novo método para fechar o jogo e pontuar todo mundo
    public void finalizarPartida(Long matchId, Integer goalsA, Integer goalsB) {
        // Busca a partida no banco
        Match match = matchRepository.findById(matchId)
                .orElseThrow(() -> new ResourceNotFoundException("Partida não encontrada com o ID informado."));

        // Atualiza a partida com o resultado real
        match.setTeamAGoals(goalsA);
        match.setTeamBGoals(goalsB);
        match.setStatus("FINALIZADO");
        matchRepository.save(match);

        // Busca todos os palpites que as pessoas fizeram para este jogo específico
        List<Guess> todosOsPalpites = guessRepository.findByMatchId(matchId);

        // Percorre cada palpite, calcula a nota e salva
        for (Guess g : todosOsPalpites) {
            Integer pontosGanhos = calcularPontuacao(g, match);
            g.setPointsEarned(pontosGanhos);
            guessRepository.save(g);
        }
    }
    public List<RankingDTO> buscarRanking() {
        return guessRepository.obterRankingGeral();
    }
}