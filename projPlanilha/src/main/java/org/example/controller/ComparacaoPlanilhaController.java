package org.example.controller;

import org.example.model.ComparacaoPlanilha;
import org.example.service.ComparacaoPlanilhaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
//comparaao de planilha, para comparar os dados de uma planilha com outra, e mostrar as diferenças entre elas, para isso, é necessário criar um endpoint para receber os dados das planilhas, e outro endpoint para mostrar as diferenças entre elas, e para isso, é necessário criar um serviço para comparar os dados das planilhas, e mostrar as diferenças entre elas, e para isso, é necessário criar um modelo para representar os dados das planilhas, e outro modelo para representar as diferenças entre as planilhas, e para isso, é necessário criar um repositório para salvar os dados das planilhas, e outro repositório para salvar as diferenças entre as planilhas, e para isso, é necessário criar um controlador para receber os dados das planilhas, e outro controlador para mostrar as diferenças entre as planilhas.
@RestController
public class ComparacaoPlanilhaController {

    @Autowired
    private ComparacaoPlanilhaService comparacaoPanilhaService;

    @PostMapping("/comparacaoplanilha")
    public ComparacaoPlanilha save(@RequestBody ComparacaoPlanilha comparacaoPlanilha){
        return comparacaoPanilhaService.save(comparacaoPlanilha);
    }
    @GetMapping("/comparacaoplanilha")
    public List<ComparacaoPlanilha> findAll(){
        return  comparacaoPanilhaService.findAll();
    }
}