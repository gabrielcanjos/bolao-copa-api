package com.gabriel.bolao.bolaocopa.repository;

import com.gabriel.bolao.bolaocopa.dto.RankingDTO;
import com.gabriel.bolao.bolaocopa.model.Guess;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface GuessRepository extends JpaRepository<Guess, Long> {

    List<Guess> findByMatchId(Long matchId);

    // Consulta que soma os pontos por usuário e ordena do maior para o menor
    @Query("SELECT new com.gabriel.bolao.bolaocopa.dto.RankingDTO(u.id, u.name, u.nationality, SUM(g.pointsEarned)) " +
            "FROM Guess g " +
            "JOIN g.user u " +
            "GROUP BY u.id, u.name, u.nationality " +
            "ORDER BY SUM(g.pointsEarned) DESC")
    List<RankingDTO> obterRankingGeral();
}