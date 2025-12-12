package br.com.ifpe.shopee.service;

import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import br.com.ifpe.shopee.api.dto.EnderecoRequest;
import br.com.ifpe.shopee.model.bd_principal.entity.Cliente;
import br.com.ifpe.shopee.model.bd_principal.entity.endereco.EnderecoDeEntrega;
import br.com.ifpe.shopee.model.bd_principal.repository.ClienteRepository;
import br.com.ifpe.shopee.model.bd_principal.repository.EnderecoEntregaRepository;

@Service
public class EnderecoService {

    @Autowired private ClienteRepository clienteRepository;
    @Autowired private EnderecoEntregaRepository enderecoRepository;

    @Transactional("principalTransactionManager")
    public EnderecoDeEntrega adicionarEnderecoEntrega(UUID idCliente, EnderecoRequest dto) {
        Cliente cliente = clienteRepository.findById(idCliente)
            .orElseThrow(() -> new IllegalArgumentException("Cliente não encontrado"));

        EnderecoDeEntrega endereco = new EnderecoDeEntrega();
        endereco.setCep(dto.getCep());
        endereco.setRua(dto.getRua());
        endereco.setBairro(dto.getBairro());
        endereco.setCidade(dto.getCidade());
        endereco.setEstado(dto.getEstado());
        endereco.setNumero(dto.getNumero());
        endereco.setComplemento(dto.getComplemento());
        endereco.setReferencia(dto.getReferencia());
        endereco.setCliente(cliente);

        return enderecoRepository.save(endereco);
    }
    
    public List<EnderecoDeEntrega> listarEnderecosDoCliente(UUID idCliente) {
        return enderecoRepository.findByClienteId(idCliente);
    }
    
    @Transactional("principalTransactionManager")
    public void removerEndereco(UUID idEndereco) {
        enderecoRepository.deleteById(idEndereco);
    }
}