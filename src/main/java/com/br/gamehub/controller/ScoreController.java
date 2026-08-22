package com.br.gamehub.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.br.gamehub.model.Score;
import com.br.gamehub.service.ScoreService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/scores")
@CrossOrigin
public class ScoreController {

    @Autowired
    private ScoreService scoreService;

    // 1. LISTAR TODOS OS SCORES
    @GetMapping
    public ResponseEntity<List<Score>> getAll() {
        return ResponseEntity.ok(scoreService.getAll());
    }

    // 2. LISTAR SCORE PELO ID
    @GetMapping("/{id}")
    public ResponseEntity<Score> getById(@PathVariable Long id) {

        Optional<Score> score = scoreService.getById(id);

        if (score.isPresent()) {
            return ResponseEntity.ok(score.get());
        }

        return ResponseEntity.notFound().build();
    }

    // 3. LISTAR SCORES POR JOGO
    @GetMapping("/game/{game}")
    public ResponseEntity<List<Score>> getByGame(@PathVariable String game) {

        return ResponseEntity.ok(scoreService.getByGame(game));
    }

    // 4. CADASTRAR SCORE
    @PostMapping
    public ResponseEntity<Score> cadastrar(
            @Valid @RequestBody Score score) {

        Optional<Score> novoScore = scoreService.cadastrarScore(score);

        if (novoScore.isPresent()) {
            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(novoScore.get());
        }

        return ResponseEntity.badRequest().build();
    }

}
