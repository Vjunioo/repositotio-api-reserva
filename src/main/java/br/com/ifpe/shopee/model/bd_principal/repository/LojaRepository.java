package br.com.ifpe.shopee.model.bd_principal.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import br.com.ifpe.shopee.model.bd_principal.entity.Loja;

@Repository
public interface LojaRepository extends JpaRepository<Loja, UUID> {}