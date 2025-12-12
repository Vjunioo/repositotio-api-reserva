package br.com.ifpe.shopee.service; // Corrigido o pacote (removemos o .api)

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import br.com.ifpe.shopee.api.dto.LojaRequest;
import br.com.ifpe.shopee.model.bd_principal.entity.Loja;
import br.com.ifpe.shopee.model.bd_principal.entity.Usuario;
import br.com.ifpe.shopee.model.bd_principal.entity.Vendedor;
import br.com.ifpe.shopee.model.bd_principal.entity.endereco.EnderecoComercial;
import br.com.ifpe.shopee.model.bd_principal.repository.LojaRepository;
import br.com.ifpe.shopee.model.bd_principal.repository.UsuarioRepository;
import br.com.ifpe.shopee.model.bd_principal.repository.VendedorRepository;

@Service
public class LojaService {

    @Autowired private LojaRepository lojaRepository;
    @Autowired private VendedorRepository vendedorRepository;
    @Autowired private UsuarioRepository usuarioRepository;

    @Transactional("principalTransactionManager")
    public Loja criarLoja(LojaRequest dto) {
        
        Usuario usuario = usuarioRepository.findById(dto.getIdVendedor())
             .orElseThrow(() -> new IllegalArgumentException("Usuário não encontrado."));

        // Cria perfil de Vendedor
        Vendedor vendedor = new Vendedor();
        vendedor.setUsuario(usuario);
        vendedor.setNome("Vendedor: " + usuario.getPessoa().getNomeCompleto());
        vendedor.setCnpj(dto.getCnpj());
        
        vendedor = vendedorRepository.save(vendedor);

        // --- CORREÇÃO AQUI: Usando SETTERS em vez de Builder ---
        EnderecoComercial endComercial = new EnderecoComercial();
        endComercial.setCep(dto.getCep());
        endComercial.setRua(dto.getRua());
        endComercial.setBairro(dto.getBairro());
        endComercial.setCidade(dto.getCidade());
        endComercial.setEstado(dto.getEstado());
        endComercial.setNumero(dto.getNumero());
        // -------------------------------------------------------

        // Cria a Loja
        Loja loja = Loja.builder()
            .nome(dto.getNome())
            .descricao(dto.getDescricao())
            .vendedor(vendedor)
            .endereco(endComercial)
            .build();
            
        loja = lojaRepository.save(loja);
        
        // Atualiza vendedor com a loja
        vendedor.setLoja(loja);
        vendedorRepository.save(vendedor);

        return loja;
    }
}