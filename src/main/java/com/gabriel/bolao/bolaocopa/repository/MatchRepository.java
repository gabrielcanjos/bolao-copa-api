package com.gabriel.bolao.bolaocopa.repository;

import com.gabriel.bolao.bolaocopa.model.Match;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MatchRepository extends JpaRepository<Match, Long> {
}
