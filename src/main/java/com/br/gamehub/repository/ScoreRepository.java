package com.br.gamehub.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.br.gamehub.model.Score;

public interface ScoreRepository extends JpaRepository<Score, Long>{

	public List<Score> findAllByGameContainingIgnoreCase(String game);

}