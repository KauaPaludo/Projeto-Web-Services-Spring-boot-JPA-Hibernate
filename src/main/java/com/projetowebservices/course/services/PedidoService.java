package com.projetowebservices.course.services;

import com.projetowebservices.course.entities.Pedido;
import com.projetowebservices.course.entities.User;
import com.projetowebservices.course.repositories.PedidoRepository;
import com.projetowebservices.course.resource.PedidoResource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PedidoService {

    @Autowired
    private PedidoRepository pedidoRepository;

    public List<Pedido> findAll(){
        return pedidoRepository.findAll();
    }
    public Pedido findById(Long id){
        Optional<Pedido> obj = pedidoRepository.findById(id);
        return obj.get();
    }
}
