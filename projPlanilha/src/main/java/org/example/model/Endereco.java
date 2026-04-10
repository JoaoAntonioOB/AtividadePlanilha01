package org.example.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
//modelo para representar os dados das planilhas, e outro modelo para representar as diferenças entre as planilhas, e para isso, é necessário criar um repositório para salvar os dados das planilhas, e outro repositório para salvar as diferenças entre as planilhas, e para isso, é necessário criar um controlador para receber os dados das planilhas, e outro controlador para mostrar as diferenças entre as planilhas.
@Document(collection = "enderecos")
public class Endereco {

    @Id
    private String id;
    private String logradouro;
    private String cidade;
    private String numero;
    private String cep;
    private String bairro;

    public Endereco() {
    }

    public Endereco(String id, String logradouro, String cidade, String numero, String cep, String bairro) {
        this.id = id;
        this.logradouro = logradouro;
        this.cidade = cidade;
        this.numero = numero;
        this.cep = cep;
        this.bairro = bairro;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getLogradouro() {
        return logradouro;
    }

    public void setLogradouro(String logradouro) {
        this.logradouro = logradouro;
    }

    public String getCidade() {
        return cidade;
    }

    public void setCidade(String cidade) {
        this.cidade = cidade;
    }

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public String getCep() {
        return cep;
    }

    public void setCep(String cep) {
        this.cep = cep;
    }

    public String getBairro() {
        return bairro;
    }

    public void setBairro(String bairro) {
        this.bairro = bairro;
    }
}
