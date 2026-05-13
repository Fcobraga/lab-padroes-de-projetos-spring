package dio.lab_padroes_de_projetos_spring.service;


import dio.lab_padroes_de_projetos_spring.model.Cliente;

public interface ClienteService {

    Iterable<Cliente> buscaTodos();

    Cliente buscaPorId(Long id);

    void inseri(Cliente cliente);

    void atualizar(Long id, Cliente cliente);

    void deletar(Long id);

}
