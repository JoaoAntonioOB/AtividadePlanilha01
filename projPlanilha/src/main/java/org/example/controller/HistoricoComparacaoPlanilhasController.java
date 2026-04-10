package org.example.controller;

import org.example.model.HistoricoComparacaoPlanilhas;
import org.example.service.HistoricoComparacaoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
//historico de comparacao de planilhas, para mostrar o historico de comparacao de planilhas, para isso, é necessário criar um endpoint para receber os dados do historico de comparacao de planilhas, e outro endpoint para mostrar o historico de comparacao de planilhas, e para isso, é necessário criar um serviço para salvar os dados do historico de comparacao de planilhas, e mostrar o historico de comparacao de planilhas, e para isso, é necessário criar um modelo para representar os dados do historico de comparacao de planilhas, e outro modelo para representar o historico de comparacao de planilhas, e para isso, é necessário criar um repositório para salvar os dados do historico de comparacao de planilhas, e outro repositório para salvar o historico de comparacao de planilhas, e para isso, é necessário criar um controlador para receber os dados do historico de comparacao de planilhas, e outro controlador para mostrar o historico de comparacao de planilhas.
@RestController
public class HistoricoComparacaoPlanilhasController {

    @Autowired
    private HistoricoComparacaoService historicoComparacaoService;

    @PostMapping("/historicocomparacaoservice")
    public HistoricoComparacaoPlanilhas save(@RequestBody HistoricoComparacaoPlanilhas endereco){
        return historicoComparacaoService.save(endereco);
    }
    @GetMapping("/historicocomparacaoservice")
    public List<HistoricoComparacaoPlanilhas> findAll(){
        return  historicoComparacaoService.findAll();
    }
}