package com.baozistore.api.controller;

import java.util.List;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;

import com.baozistore.api.model.Cliente;
import com.baozistore.api.model.Produto;
import com.baozistore.api.model.Pedido;

import com.baozistore.api.repository.ClienteRepository;
import com.baozistore.api.repository.ProdutoRepository;
import com.baozistore.api.repository.PedidoRepository;

@RestController
@RequestMapping("/pedidos")
public class PedidoController {

    private final PedidoRepository repository;
    private final ClienteRepository clienteRepository;
    private final ProdutoRepository produtoRepository;

    public PedidoController(
            PedidoRepository repository,
            ClienteRepository clienteRepository,
            ProdutoRepository produtoRepository) {

        this.repository = repository;
        this.clienteRepository = clienteRepository;
        this.produtoRepository = produtoRepository;
    }

    public record PedidoRequest(
            Long clienteId,
            Long produtoId,
            Integer quantidade) {
    }

    @PostMapping
    public ResponseEntity<Pedido> criar(@RequestBody PedidoRequest dados) {

        if (dados.clienteId() == null ||
            dados.produtoId() == null ||
            dados.quantidade() == null ||
            dados.quantidade() <= 0) {

            return ResponseEntity.badRequest().build();
        }

        Cliente cliente = clienteRepository
                .findById(dados.clienteId()).orElse(null);

        Produto produto = produtoRepository
                .findById(dados.produtoId()).orElse(null);

        if (cliente == null || produto == null) {
            return ResponseEntity.notFound().build();
        }

        Pedido pedido = new Pedido();
        pedido.setCliente(cliente);
        pedido.setProduto(produto);
        pedido.setQuantidade(dados.quantidade());

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(repository.save(pedido));
    }

    @GetMapping
    public List<Pedido> listar() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Pedido> buscar(@PathVariable("id") Long id) {
        return repository.findById(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable("id") Long id) {
        if (!repository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }

        repository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}