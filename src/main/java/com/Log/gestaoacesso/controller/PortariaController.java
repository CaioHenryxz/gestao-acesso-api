package com.Log.gestaoacesso.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/portaria") // Todas as rotas aqui começarão com /portaria
public class PortariaController {

    /**
     * Endpoint de exemplo para a portaria liberar um acesso.
     * Recebe um JSON simples, como: { "nomeVisitante": "Fulano de Tal" }
     */
    @PostMapping("/liberar-acesso")
    public ResponseEntity<String> liberarAcesso(@RequestBody DadosLiberacaoDTO dados) {
        
        // --- A LÓGICA DO SEU PROJETO IRIA AQUI ---
        // Ex: salvar no banco que o visitante "dados.nomeVisitante()" entrou
        // ...
        
        String mensagem = "Acesso liberado para: " + dados.nomeVisitante();
        System.out.println(mensagem); // Mostra no console do NetBeans
        
        // Retorna uma resposta de Sucesso (200 OK)
        return ResponseEntity.ok(mensagem);
    }
    
    // DTO simples só para este método (poderia ficar em um arquivo separado no pacote dto)
    record DadosLiberacaoDTO(String nomeVisitante) {}
}