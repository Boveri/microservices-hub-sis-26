package com.github.Boveri.ms.pedidos.repository;

import com.github.Boveri.ms.pedidos.dto.PedidoDTO;
import com.github.Boveri.ms.pedidos.entities.Pedido;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PedidoRepository extends JpaRepository<Pedido, Long> {
}
