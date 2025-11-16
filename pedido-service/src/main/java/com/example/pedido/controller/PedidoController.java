package com.example.pedido.controller;

import com.example.pedido.dto.PedidoDto;
import com.example.pedido.metrics.PedidoMetrics;
import com.example.pedido.service.PedidoService;
import org.slf4j.MDC;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/pedidos")
public class PedidoController {

    private final PedidoService service;
    private final PedidoMetrics metrics;

    public PedidoController(PedidoService service, PedidoMetrics metrics) {
        this.service = service;
        this.metrics = metrics;
    }

    @PostMapping
    public ResponseEntity<PedidoDto> criar(@RequestParam String usuarioId, @RequestParam BigDecimal valor) {
        String pedidoId = java.util.UUID.randomUUID().toString();
        MDC.put("pedidoId", pedidoId);
        try {
            var resposta = metrics.getProcessamentoTimer().record(() -> service.criarPedido(usuarioId, valor));
            metrics.registrarValorPedido(valor);
            return ResponseEntity.ok(resposta);
        } finally {
            MDC.remove("pedidoId");
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<PedidoDto> buscar(@PathVariable String id) {
        return service.buscar(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping
    public List<PedidoDto> listar() {
        return service.listar();
    }
}