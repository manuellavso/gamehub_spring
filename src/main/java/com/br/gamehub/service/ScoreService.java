package com.br.gamehub.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.br.gamehub.model.Score;
import com.br.gamehub.repository.ScoreRepository;

@Service // INDICA QUE É UMA CLASSE DE SERVIÇO
public class ScoreService { // GUARDA AS REGRAS DE NEGÓCIO DO SCORE

    // INJEÇÃO DE DEPENDÊNCIA
    @Autowired
    private ScoreRepository scoreRepository;

    // 1. LISTAGEM DE SCORES
    public List<Score> getAll() {
        return scoreRepository.findAll();
    }

    // 2. LISTAR PELO ID
    public Optional<Score> getById(Long id) {
        return scoreRepository.findById(id);
    }
    
    //3. LISTAR PELO JOGO
    public List<Score> getByGame(String game) {
        return scoreRepository.findAllByGameContainingIgnoreCase(game);
    }

    // 4. CADASTRAR SCORE
    public Optional<Score> cadastrarScore(Score score) {

        // GARANTE QUE O ID SEJA GERADO AUTOMATICAMENTE
        score.setId(null);

        return Optional.of(scoreRepository.save(score));
    }
}