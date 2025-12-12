package br.com.ifpe.shopee.service; // Certifique-se que o pacote está correto

import java.util.List;
import java.util.UUID; // Import necessário

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.com.ifpe.shopee.model.bd_secundario.entity.Produto;
import br.com.ifpe.shopee.model.bd_secundario.repository.ProdutoRepository;

@Service
public class ProdutoService {

    @Autowired private ProdutoRepository produtoRepository;

    public List<Produto> listarTodos() {
        return produtoRepository.findAll();
    }

    public Produto buscarPorId(String id) {
        // --- CORREÇÃO AQUI: Convertendo String para UUID ---
        UUID uuid;
        try {
            uuid = UUID.fromString(id);
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("ID inválido: " + id);
        }

        return produtoRepository.findById(uuid)
            .orElseThrow(() -> new IllegalArgumentException("Produto não encontrado com ID: " + id));
    }
}