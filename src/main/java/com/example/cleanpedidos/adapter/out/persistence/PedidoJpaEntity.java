package com.example.cleanpedidos.adapter.out.persistence;

import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Embeddable;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Table;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "pedidos")
public class PedidoJpaEntity {
    @Id
    @Column(name = "id", nullable = false, length = 36)
    private String id;

    @Column(name = "cliente_nombre", nullable = false)
    private String clienteNombre;

    @Column(name = "estado", nullable = false)
    private String estado;

    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "pedido_lineas", joinColumns = @JoinColumn(name = "pedido_id"))
    private List<LineaPedidoEmbeddable> lineas = new ArrayList<>();

    protected PedidoJpaEntity() {
    }

    public PedidoJpaEntity(String id, String clienteNombre, String estado, List<LineaPedidoEmbeddable> lineas) {
        this.id = id;
        this.clienteNombre = clienteNombre;
        this.estado = estado;
        this.lineas = lineas;
    }

    public String getId() {
        return id;
    }

    public String getClienteNombre() {
        return clienteNombre;
    }

    public String getEstado() {
        return estado;
    }

    public List<LineaPedidoEmbeddable> getLineas() {
        return lineas;
    }

    @Embeddable
    public static class LineaPedidoEmbeddable {
        @Column(name = "producto_nombre", nullable = false)
        private String productoNombre;

        @Column(name = "cantidad", nullable = false)
        private int cantidad;

        @Column(name = "precio_unitario", nullable = false, precision = 19, scale = 2)
        private BigDecimal precioUnitario;

        protected LineaPedidoEmbeddable() {
        }

        public LineaPedidoEmbeddable(String productoNombre, int cantidad, BigDecimal precioUnitario) {
            this.productoNombre = productoNombre;
            this.cantidad = cantidad;
            this.precioUnitario = precioUnitario;
        }

        public String getProductoNombre() {
            return productoNombre;
        }

        public int getCantidad() {
            return cantidad;
        }

        public BigDecimal getPrecioUnitario() {
            return precioUnitario;
        }
    }
}