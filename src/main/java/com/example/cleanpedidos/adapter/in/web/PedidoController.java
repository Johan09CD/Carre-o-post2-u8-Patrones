package com.example.cleanpedidos.adapter.in.web;

import com.example.cleanpedidos.adapter.in.web.dto.CrearPedidoRequest;
import com.example.cleanpedidos.adapter.in.web.dto.PedidoResponse;
import com.example.cleanpedidos.domain.entity.Pedido;
import com.example.cleanpedidos.domain.valueobject.PedidoId;
import com.example.cleanpedidos.usecase.ConsultarPedidoUseCase;
import com.example.cleanpedidos.usecase.CrearPedidoUseCase;
import com.example.cleanpedidos.usecase.dto.LineaPedidoDto;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/api/pedidos")
public class PedidoController {
    private final CrearPedidoUseCase crearUseCase;
    private final ConsultarPedidoUseCase consultarUseCase;

    public PedidoController(CrearPedidoUseCase crearUseCase, ConsultarPedidoUseCase consultarUseCase) {
        this.crearUseCase = crearUseCase;
        this.consultarUseCase = consultarUseCase;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Map<String, String> crear(@Valid @RequestBody CrearPedidoRequest req) {
        PedidoId id = crearUseCase.ejecutar(
                req.clienteNombre(),
                req.lineas().stream()
                        .map(l -> new LineaPedidoDto(l.productoNombre(), l.cantidad(), l.precioUnitario()))
                        .toList()
        );
        return Map.of("pedidoId", id.toString());
    }

    @GetMapping("/{id}")
    public PedidoResponse buscar(@PathVariable String id) {
        Pedido pedido = consultarUseCase.buscarPorId(new PedidoId(UUID.fromString(id)));
        return toResponse(pedido);
    }

    @GetMapping
    public List<PedidoResponse> listar() {
        return consultarUseCase.listarTodos().stream().map(this::toResponse).toList();
    }

    private PedidoResponse toResponse(Pedido pedido) {
        return new PedidoResponse(
                pedido.getId().toString(),
                pedido.getClienteNombre(),
                pedido.getEstado().name(),
                pedido.calcularTotal().cantidad(),
                pedido.getLineas().stream()
                        .map(l -> new PedidoResponse.LineaResponse(
                                l.productoNombre(),
                                l.cantidad(),
                                l.precioUnitario().cantidad(),
                                l.subtotal().cantidad()
                        ))
                        .toList()
        );
    }
}