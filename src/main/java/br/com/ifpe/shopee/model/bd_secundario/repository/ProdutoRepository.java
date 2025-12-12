package br.com.ifpe.shopee.model.bd_secundario.repository;

import java.util.List;
import java.util.UUID;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import br.com.ifpe.shopee.model.bd_secundario.entity.Produto;
import br.com.ifpe.shopee.model.enums.StatusDeProdutoEnum;

@Repository
public interface ProdutoRepository extends MongoRepository<Produto, UUID> { 

    List<Produto> findByStatus(StatusDeProdutoEnum status);
}