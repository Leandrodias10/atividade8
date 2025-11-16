package com.example.pedido.dto;

import java.math.BigDecimal;

public record PedidoDto(String id, String usuarioId, BigDecimal valor) {}
