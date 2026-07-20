package com.filmes.screenmatch_api.service;

import com.filmes.screenmatch_api.modelo.TituloOmdb;
import com.google.gson.FieldNamingPolicy;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import org.springframework.stereotype.Service;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

@Service //Isso avisa ao Spring: "Esta classe contém regras de negócio e consumo de dados, gerencie ela para mim"
public class ConsumoApiService {

    public TituloOmdb buscarFilme(String nome) {
        String endereco = "https://www.omdbapi.com/?t=" + nome.replace(" ", "+") + "&apikey=a484d8f4";

        // 5. BLOCO DE PROTEÇÃO:
        // Como vamos acessar a internet, usamos o try/catch para evitar que o programa feche sozinho se a internet cair.
        try {
            // 6. O CLIENTE HTTP (O MENSAGEIRO):
            // Cria um objeto nativo do Java responsável por fazer chamadas de rede.
            HttpClient client = HttpClient.newHttpClient();

            // 7. A REQUISIÇÃO (A CARTA):
            // Cria a requisição em si, dizendo para onde ela deve ir (a nossa variável 'endereco').
            HttpRequest request = HttpRequest.newBuilder().uri(URI.create(endereco)).build();

            // 8. O ENVIO E A RESPOSTA:
            // O cliente envia a requisição e guarda a resposta. O BodyHandlers.ofString() diz para ler a resposta como texto.
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

            // 9. EXTRAÇÃO DO TEXTO JSON:
            // Pega apenas o "corpo" da resposta (os dados úteis) e guarda numa String.
            String json = response.body();

            // 10. CONFIGURAÇÃO DO GSON (A FÁBRICA):
            // Cria o Gson ensinando a ele que o JSON da internet usa Letras Maiúsculas (Title, Year),
            // para que ele consiga encaixar nas nossas variáveis minúsculas (title, year) do Record.
            Gson gson = new GsonBuilder().setFieldNamingPolicy(FieldNamingPolicy.UPPER_CAMEL_CASE).create();

            // 11. DESSERIALIZAÇÃO (A MÁGICA):
            // O Gson pega o texto 'json' e converte automaticamente em um objeto Java da classe 'TituloOmdb'.
            TituloOmdb meuTitulo = gson.fromJson(json, TituloOmdb.class);

            // 12. O RETORNO:
            // Devolve o objeto pronto. O Spring Boot, por trás dos panos, pega esse objeto,
            // transforma de volta em JSON e joga na tela do navegador do usuário.
            return meuTitulo;

            // 13. TRATAMENTO DE ERRO:
            // Se qualquer coisa der errado dentro do "try", o código pula pra cá.
        } catch (Exception e) {
            // 14. O ALERTA DE FALHA:
            // "Lança" uma exceção avisando ao Spring que ocorreu um erro fatal, parando a execução.
            throw new RuntimeException("Erro ao buscar o filme: " + e.getMessage());

        }

    }
}
