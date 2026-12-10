package com.example.lojajogos.controller;

import com.example.lojajogos.entities.Jogo;
import com.example.lojajogos.repository.JogoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/jogos")
public class JogoController {

    @Autowired
    private JogoRepository jogoRepository;

    @PostMapping
    public Jogo cadastrarJogo(@RequestBody Jogo jogo) {
        return jogoRepository.save(jogo);
    }

    @GetMapping
    public List<Jogo> listarJogos() {
        return jogoRepository.findAll();
    }
}