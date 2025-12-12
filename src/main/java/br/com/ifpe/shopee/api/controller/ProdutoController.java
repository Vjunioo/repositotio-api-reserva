package br.com.ifpe.shopee.api.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import br.com.ifpe.shopee.model.bd_secundario.entity.Produto;
import br.com.ifpe.shopee.service.ProdutoService;

@RestController
@RequestMapping("/api/produtos")
@CrossOrigin(origins = "*")
public class ProdutoController {

    @Autowired private ProdutoService produtoService;

    // Rota: Listagem (Pública)
    @GetMapping
    public ResponseEntity<List<Produto>> listarTodos() {
        return ResponseEntity.ok(produtoService.listarTodos());
    }

    // Rota: Detalhe (Pública)
    @GetMapping("/{id}")
    public ResponseEntity<Produto> detalhar(@PathVariable String id) {
        return ResponseEntity.ok(produtoService.buscarPorId(id));
    }
}