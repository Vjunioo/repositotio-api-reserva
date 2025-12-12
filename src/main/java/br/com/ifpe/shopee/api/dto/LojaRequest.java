package br.com.ifpe.shopee.api.dto;

import java.util.UUID;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class LojaRequest {
    @NotNull(message = "ID do vendedor é obrigatório")
    private UUID idVendedor;

    @NotBlank(message = "Nome da loja é obrigatório")
    private String nome;

    private String descricao;
    
    @NotBlank(message = "CNPJ é obrigatório")
    private String cnpj; // Será salvo no Vendedor

    // Endereço Comercial da Loja
    @NotBlank private String cep;
    @NotBlank private String rua;
    @NotBlank private String bairro;
    @NotBlank private String cidade;
    @NotBlank private String estado;
    @NotBlank private String numero;
}