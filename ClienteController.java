package com.exemplo.clientes_api.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.exemplo.clientes_api.model.Cliente;
import com.exemplo.clientes_api.repository.ClienteRepository;

@RestController
@RequestMapping("/clientes")
public class ClienteController {

    private ClienteRepository clienteRepository;

    public ClienteController(ClienteRepository clienteRepository){
        this.clienteRepository = clienteRepository;
    }

    @PostMapping
    public Cliente salvar(@RequestBody Cliente cliente){
        return clienteRepository.save(cliente);
    }

    @GetMapping
    public List<Cliente> listar(){
        return clienteRepository.findAll();
    }

    @GetMapping("/{id}")
    public Cliente buscarPorId(@PathVariable("id") Long id){
        return clienteRepository.findById(id).orElse(null);
    }

    @DeleteMapping("/{id}")
    public String deletar(@PathVariable("id") Long id){
        clienteRepository.deleteById(id);
        return "Cliente deletado com sucesso!";
    }

    @GetMapping("/buscarPorNome")
    public List<Cliente> buscarPorNome(@RequestParam("nome") String nome){
        return clienteRepository.findByNome(nome);
    }

    @GetMapping("/buscarPorNomeParcial")
    public List<Cliente> buscarPorNomeParcial(@RequestParam("nome") String nome){
        return clienteRepository.findByNomeStartingWith(nome);
    }

    @GetMapping("/buscarPorEmail")
    public Cliente buscarPorEmail(@RequestParam("email") String email){
        return clienteRepository.findByEmail(email);
    }
}