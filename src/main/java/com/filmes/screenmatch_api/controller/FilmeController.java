package com.filmes.screenmatch_api.controller;

import com.filmes.screenmatch_api.modelo.TituloOmdb;
import com.filmes.screenmatch_api.service.ConsumoApiService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

// 1. A ANOTAÇÃO DA CLASSE:
// Diz ao Spring Boot: "Esta classe vai receber requisições da internet e devolver dados puros (JSON)."
@RestController
public class FilmeController {
    @Autowired
    private ConsumoApiService consumoApi;

    // 2. A ROTA (ENDPOINT):
    // Diz ao Spring: "Quando alguém acessar a URL base + '/filmes' pelo navegador, rode este método."
    @GetMapping("/filmes")
    public TituloOmdb obterFilme(@RequestParam String nome) {
        return consumoApi.buscarFilme(nome);

    }
}
