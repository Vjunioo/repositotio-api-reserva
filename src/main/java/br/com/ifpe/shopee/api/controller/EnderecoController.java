package br.com.ifpe.shopee.api.controller;

import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.ifpe.shopee.api.dto.EnderecoRequest;
import br.com.ifpe.shopee.model.bd_principal.entity.endereco.EnderecoDeEntrega;
import br.com.ifpe.shopee.service.EnderecoService;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/clientes") // Endpoints aninhados ao cliente
@CrossOrigin(origins = "*")
public class EnderecoController {

    @Autowired private EnderecoService enderecoService;

    // Rota: CRUD Create Address
    @PostMapping("/{idCliente}/enderecos")
    public ResponseEntity<EnderecoDeEntrega> adicionarEndereco(
            @PathVariable UUID idCliente,
            @RequestBody @Valid EnderecoRequest request) {
        
        EnderecoDeEntrega endereco = enderecoService.adicionarEnderecoEntrega(idCliente, request);
        return ResponseEntity.status(HttpStatus.CREATED).body(endereco);
    }

    // Rota: CRUD Read Addresses
    @GetMapping("/{idCliente}/enderecos")
    public ResponseEntity<List<EnderecoDeEntrega>> listarEnderecos(@PathVariable UUID idCliente) {
        return ResponseEntity.ok(enderecoService.listarEnderecosDoCliente(idCliente));
    }

    // Rota: CRUD Delete Address
    @DeleteMapping("/enderecos/{idEndereco}")
    public ResponseEntity<Void> removerEndereco(@PathVariable UUID idEndereco) {
        enderecoService.removerEndereco(idEndereco);
        return ResponseEntity.noContent().build();
    }
}