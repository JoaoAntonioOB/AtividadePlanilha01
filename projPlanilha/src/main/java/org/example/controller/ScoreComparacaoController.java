package org.example.controller;

import org.example.model.ScoreComparacao;
import org.example.service.ScoreComparacaoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
//controlador para receber os dados das planilhas, e outro controlador para mostrar as diferenças entre as planilhas, e para isso, é necessário criar um serviço para comparar os dados das planilhas, e mostrar as diferenças entre elas, e para isso, é necessário criar um modelo para representar os dados das planilhas, e outro modelo para representar as diferenças entre as planilhas, e para isso, é necessário criar um repositório para salvar os dados das planilhas, e outro repositório para salvar as diferenças entre as planilhas, e para isso, é necessário criar um controlador para receber os dados das planilhas, e outro controlador para mostrar as diferenças entre as planilhas.
@RestController
public class ScoreComparacaoController {

    @Autowired
    private ScoreComparacaoService scoreComparacaoService;

    @PostMapping("/scorecomparacao")
    public ScoreComparacao save(@RequestBody ScoreComparacao scoreComparacao){
        return scoreComparacaoService.save(scoreComparacao);
    }
    @GetMapping("/scorecomparacao")
    public List<ScoreComparacao> findAll(){
        return  scoreComparacaoService.findAll();
    }

}