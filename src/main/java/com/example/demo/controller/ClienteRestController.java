package com.example.demo.controller;

import com.example.demo.model.Cliente;
import com.example.demo.service.impl.ClienteServiceImpl;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("clientes")
public class ClienteRestController {

    private final ClienteServiceImpl clienteService;

    public ClienteRestController(ClienteServiceImpl clienteService) {
        this.clienteService = clienteService;
    }

    @GetMapping
    public ResponseEntity<Iterable<Cliente>> buscarTodos() {
        return ResponseEntity.ok(this.clienteService.buscarTodos());
    }

    @GetMapping("{id}")
    public ResponseEntity<Cliente> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(this.clienteService.buscarPorId(id));
    }

    @PostMapping
    public ResponseEntity<Cliente> inserir (@RequestBody Cliente cliente) {
        this.clienteService.inserirCliente(cliente);
        return ResponseEntity.ok(cliente);
    }

    @PutMapping("{id}")
    public ResponseEntity<Cliente> atualizar (@RequestBody Cliente cliente, @PathVariable Long id) {
        this.clienteService.atualizar(id, cliente);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("{id}")
    public ResponseEntity<Cliente> deletar (@PathVariable Long id) {
        this.clienteService.deletar(id);
        return ResponseEntity.ok().build();
    }


}
