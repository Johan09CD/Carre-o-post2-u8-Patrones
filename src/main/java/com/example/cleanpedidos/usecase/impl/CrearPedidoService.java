package com.example.cleanpedidos.usecase.impl;

import com.example.cleanpedidos.domain.entity.Pedido;
import com.example.cleanpedidos.domain.valueobject.Dinero;
import com.example.cleanpedidos.domain.valueobject.PedidoId;
import com.example.cleanpedidos.usecase.CrearPedidoUseCase;
import com.example.cleanpedidos.usecase.dto.LineaPedidoDto;
import com.example.cleanpedidos.usecase.port.PedidoRepositoryPort;

import java.util.List;
import java.util.Objects;

public class CrearPedidoService implements CrearPedidoUseCase {
    private final PedidoRepositoryPort repo;

    public CrearPedidoService(PedidoRepositoryPort repo) {
        this.repo = Objects.requireNonNull(repo, "repo no puede ser nulo");
    }

    @Override
    public PedidoId ejecutar(String clienteNombre, List<LineaPedidoDto> lineas) {
        if (lineas == null || lineas.isEmpty()) {
            throw new IllegalArgumentException("El pedido debe tener al menos una linea");
        }

        Pedido pedido = new Pedido(PedidoId.nuevo(), clienteNombre);
        lineas.forEach(l -> pedido.agregarLinea(
                l.productoNombre(),
                l.cantidad(),
                new Dinero(l.precioUnitario())
        ));
        pedido.confirmar();
        repo.guardar(pedido);
        return pedido.getId();
    }
}