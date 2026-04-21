package com.example.cleanpedidos.adapter.in.web.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;
import java.util.List;

public record CrearPedidoRequest(
        @NotBlank(message = "clienteNombre es obligatorio")
        String clienteNombre,
        @NotEmpty(message = "lineas es obligatorio")
        List<@Valid LineaRequest> lineas
) {
    public record LineaRequest(
            @NotBlank(message = "productoNombre es obligatorio")
            String productoNombre,
            @Min(value = 1, message = "cantidad debe ser mayor a cero")
            int cantidad,
            @NotNull(message = "precioUnitario es obligatorio")
            @DecimalMin(value = "0.0", inclusive = true, message = "precioUnitario no puede ser negativo")
            BigDecimal precioUnitario
    ) {
    }
}