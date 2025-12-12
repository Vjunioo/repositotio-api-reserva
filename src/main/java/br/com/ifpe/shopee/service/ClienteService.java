package br.com.ifpe.shopee.service;

import java.sql.Date;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import br.com.ifpe.shopee.api.dto.ClienteRequest;
import br.com.ifpe.shopee.model.bd_principal.entity.Cliente;
import br.com.ifpe.shopee.model.bd_principal.entity.Pessoa;
import br.com.ifpe.shopee.model.bd_principal.entity.Usuario;
import br.com.ifpe.shopee.model.bd_principal.entity.contato.ContatoDeLogin;
import br.com.ifpe.shopee.model.bd_principal.entity.endereco.EnderecoDeCadastro;
import br.com.ifpe.shopee.model.bd_principal.repository.ClienteRepository;
import br.com.ifpe.shopee.model.bd_principal.repository.PessoaRepository;
import br.com.ifpe.shopee.model.bd_principal.repository.UsuarioRepository;

@Service
public class ClienteService {

    @Autowired private PessoaRepository pessoaRepository;
    @Autowired private UsuarioRepository usuarioRepository;
    @Autowired private ClienteRepository clienteRepository;


    @Transactional("principalTransactionManager")
    public Cliente criarClienteCompleto(ClienteRequest dto) {
        

        if (pessoaRepository.existsByCpf(dto.getCpf())) {
            throw new IllegalArgumentException("CPF já cadastrado no sistema.");
        }

    
        EnderecoDeCadastro enderecoCadastro = new EnderecoDeCadastro();
        enderecoCadastro.setCep(dto.getCep());
        enderecoCadastro.setRua(dto.getRua());
        enderecoCadastro.setBairro(dto.getBairro());
        enderecoCadastro.setCidade(dto.getCidade());
        enderecoCadastro.setEstado(dto.getEstado());
        enderecoCadastro.setNumero(dto.getNumero());
        

        Pessoa pessoa = Pessoa.builder()
            .nomeCompleto(dto.getNomeCompleto())
            .cpf(dto.getCpf())
            .nacionalidade(dto.getNacionalidade())
            .dataNascimento(Date.valueOf(dto.getDataNascimento()))
            .endereco(enderecoCadastro)
            .build();
        
        pessoaRepository.save(pessoa); 


        Usuario usuario = Usuario.builder()
            .senha(dto.getSenha()) 
            .pessoa(pessoa)
            .build();
        
        usuarioRepository.save(usuario);


        ContatoDeLogin contatoLogin = new ContatoDeLogin();
        contatoLogin.setValor(dto.getEmail());
        contatoLogin.setUsuario(usuario);
        
        Cliente cliente = new Cliente();
        cliente.setUsuario(usuario);
        cliente.setNome("Cliente: " + pessoa.getNomeCompleto());
        
        return clienteRepository.save(cliente);
    }
}