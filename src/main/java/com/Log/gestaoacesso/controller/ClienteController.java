package com.Log.gestaoacesso.controller;

import com.Log.gestaoacesso.dto.DadosPortariaDTO;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/cliente") // Todas as rotas aqui começarão com /cliente
public class ClienteController {

    /**
     * Exemplo de endpoint GET para buscar relatórios.
     * @return 
     */
    @GetMapping("/relatorios")
    public ResponseEntity<List<String>> buscarRelatorios() {
        // --- A LÓGICA DO SEU PROJETO IRIA AQUI ---
        // Ex: buscar no banco os relatórios deste cliente
        // ...
        
        // Apenas dados de exemplo
        List<String> relatorios = List.of(
                "Relatório de Acesso - Outubro",
                "Relatório de Acesso - Setembro"
        );
        
        return ResponseEntity.ok(relatorios);
    }

    /**
     * Exemplo de endpoint POST para o cliente cadastrar uma nova portaria.
     * @param dados
     * @return 
     */
    @PostMapping("/cadastrar-portaria")
    public ResponseEntity<String> cadastrarPortaria(@RequestBody DadosPortariaDTO dados) {
        
        // --- A LÓGICA DO SEU PROJETO IRIA AQUI ---
        // Ex: salvar nova portaria no banco
        // ...
        
        String mensagem = "Portaria '" + dados.nomePortaria() + "' cadastrada no endereço: " + dados.endereco();
        System.out.println(mensagem); // Mostra no console
        
        return ResponseEntity.ok(mensagem);
    }
}