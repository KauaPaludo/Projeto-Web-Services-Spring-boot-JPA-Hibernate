package com.projetowebservices.course.repositories;

import com.projetowebservices.course.entities.Pedido;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PedidoRepository extends JpaRepository<Pedido,Long> {
}
