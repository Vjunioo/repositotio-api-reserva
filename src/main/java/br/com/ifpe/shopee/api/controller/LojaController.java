package br.com.ifpe.shopee.api.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.ifpe.shopee.api.dto.LojaRequest;
import br.com.ifpe.shopee.model.bd_principal.entity.Loja;
import br.com.ifpe.shopee.service.LojaService;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/lojas")
@CrossOrigin(origins = "*")
public class LojaController {

    @Autowired private LojaService lojaService;

    // Rota: Cadastro de Loja
    @PostMapping
    public ResponseEntity<Loja> criarLoja(@RequestBody @Valid LojaRequest request) {
        Loja lojaCriada = lojaService.criarLoja(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(lojaCriada);
    }
}