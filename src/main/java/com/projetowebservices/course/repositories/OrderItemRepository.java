package com.projetowebservices.course.repositories;

import com.projetowebservices.course.entities.OrderItem;
import com.projetowebservices.course.entities.OrderItemPK;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderItemRepository extends JpaRepository<OrderItem, OrderItemPK> {
}
