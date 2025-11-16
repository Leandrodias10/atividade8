package com.example.pedido.service;

import com.example.pedido.dto.PedidoDto;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class PedidoService {

    private final Map<String, PedidoDto> store = new ConcurrentHashMap<>();

    public PedidoDto criarPedido(String usuarioId, BigDecimal valor) {
        String id = UUID.randomUUID().toString();
        PedidoDto p = new PedidoDto(id, usuarioId, valor);
        store.put(id, p);
        return p;
    }

    public Optional<PedidoDto> buscar(String id) {
        return Optional.ofNullable(store.get(id));
    }

    public List<PedidoDto> listar() {
        return new ArrayList<>(store.values());
    }
}