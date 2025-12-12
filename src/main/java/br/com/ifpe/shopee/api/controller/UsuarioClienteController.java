package br.com.ifpe.shopee.api.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

import br.com.ifpe.shopee.api.dto.ClienteRequest;
import br.com.ifpe.shopee.model.bd_principal.entity.Cliente;
import br.com.ifpe.shopee.service.ClienteService;

@RestController
@RequestMapping("/api/usuarios")
@CrossOrigin(origins = "*") 
public class UsuarioClienteController {

    @Autowired private ClienteService clienteService;

    // Rota: Cadastro de Usuário e Pessoa
    @PostMapping("/cliente")
    public ResponseEntity<Cliente> criarCliente(@RequestBody @Valid ClienteRequest request) {
        Cliente clienteCriado = clienteService.criarClienteCompleto(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(clienteCriado);
    }
    
    // Simulação de Login para Mobile (Retorna o Usuario e ID do Cliente se houver)
    // Em produção, isso retornaria um JWT Token
    @PostMapping("/login")
    public ResponseEntity<String> loginSimulado(@RequestBody Object loginData) {
        // Implementar lógica de checagem de senha aqui
        return ResponseEntity.ok("Login realizado com sucesso (Simulado)");
    }
}