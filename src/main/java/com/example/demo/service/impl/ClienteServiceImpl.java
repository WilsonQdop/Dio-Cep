package com.example.demo.service.impl;

import com.example.demo.model.Cliente;
import com.example.demo.model.ClienteRepository;
import com.example.demo.model.Endereco;
import com.example.demo.model.EnderecoRepository;
import com.example.demo.service.ClienteService;
import com.example.demo.service.ViaCepService;
import org.springframework.stereotype.Service;

@Service
public class ClienteServiceImpl implements ClienteService {

    private final ClienteRepository clienteRepository;
    private final EnderecoRepository enderecoRepository;
    private final ViaCepService viaCepService;

    public ClienteServiceImpl(ClienteRepository clienteRepository, EnderecoRepository enderecoRepository,
                              ViaCepService viaCepService) {
        this.clienteRepository = clienteRepository;
        this.enderecoRepository = enderecoRepository;
        this.viaCepService = viaCepService;
    }

    @Override
    public Iterable<Cliente> buscarTodos() {
        return clienteRepository.findAll();
    }

    @Override
    public Cliente buscarPorId(Long id) {
        return clienteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuário não achado"));
    }

    @Override
    public void inserirCliente(Cliente cliente) {

        salvarClienteComCep(cliente);
    }

    @Override
    public void atualizar(Long id, Cliente cliente) {
        Cliente novoCliente = this.buscarPorId(id);

        salvarClienteComCep(cliente);

    }

    @Override
    public void deletar(Long id) {
        this.clienteRepository.deleteById(id);
    }

    private void salvarClienteComCep(Cliente cliente) {
        String cep = cliente.getEndereco().getCep();
        Endereco endereco =  this.enderecoRepository.findById(cep).orElseGet(() -> {
            Endereco novoEndereco = viaCepService.consultarCep(cep);
            this.enderecoRepository.save(novoEndereco);
            return novoEndereco;
        });

        cliente.setEndereco(endereco);

        this.clienteRepository.save(cliente);
    }


}
