package com.example.pedido.metrics;

import io.micrometer.core.instrument.MeterRegistry;
import io.micrometer.core.instrument.Timer;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class PedidoMetrics {
    private final MeterRegistry registry;
    private final Timer processamentoTimer;

    public PedidoMetrics(MeterRegistry registry) {
        this.registry = registry;
        this.processamentoTimer = Timer.builder("pedidos.processamento.time")
                .description("Tempo de processamento do pedido")
                .publishPercentiles(0.5, 0.95)
                .register(registry);
    }

    public void registrarValorPedido(BigDecimal valor) {
        registry.summary("pedidos.valor").record(valor.doubleValue());
    }

    public Timer getProcessamentoTimer() {
        return processamentoTimer;
    }
}