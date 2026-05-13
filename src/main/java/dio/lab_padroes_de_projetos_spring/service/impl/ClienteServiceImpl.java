package dio.lab_padroes_de_projetos_spring.service.impl;

import dio.lab_padroes_de_projetos_spring.model.*;
import dio.lab_padroes_de_projetos_spring.service.ClienteService;
import dio.lab_padroes_de_projetos_spring.service.ViaCepServise;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class ClienteServiceImpl implements ClienteService {

@Autowired
private EnderecoRepository enderecoRepository;
@Autowired
private ViaCepServise viaCepServise;
@Autowired
private ClienteRepository clienteRepository;


    @Override
    public Iterable<Cliente> buscaTodos() {
        return clienteRepository.findAll();
    }
    @Override
    public Cliente buscaPorId(Long id) {
        Optional<Cliente> cliente = clienteRepository.findById(id);
        return cliente.get();
    }

    @Override
    public void inseri(Cliente cliente) {
        salvaClienteComCep(cliente);
    }

    @Override
    public void atualizar(Long id, Cliente cliente) {
        Optional<Cliente> clienteBd = clienteRepository.findById(id);
        if (clienteBd.isPresent()){
            salvaClienteComCep(cliente);
        }
    }
    @Override
    public void deletar(Long id) {
        clienteRepository.deleteById(id);
    }

    private void salvaClienteComCep(Cliente cliente){
        String cep = cliente.getEndereco().getCep();
        Endereco endereco = enderecoRepository.findById(cep).orElseGet(() -> {
            Endereco novoEndereco = viaCepServise.consultarCep(cep);
            enderecoRepository.save(novoEndereco);
            return novoEndereco;
        });
        cliente.setEndereco(endereco);
        clienteRepository.save(cliente);
    }
}
