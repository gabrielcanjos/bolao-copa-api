package com.gabriel.bolao.bolaocopa.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class RankingDTO {
    private Long userId;
    private String name;
    private String nationality;
    private Long totalPoints;
}