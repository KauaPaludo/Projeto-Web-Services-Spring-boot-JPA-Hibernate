package com.projetowebservices.course.services;

import com.projetowebservices.course.entities.Category;
import com.projetowebservices.course.entities.Pedido;
import com.projetowebservices.course.repositories.CategoryRepository;
import com.projetowebservices.course.repositories.PedidoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CategoryService {

    @Autowired
    private CategoryRepository categoryRepository;

    public List<Category> findAll(){
        return categoryRepository.findAll();
    }
    public Category findById(Long id){
        Optional<Category> obj = categoryRepository.findById(id);
        return obj.get();
    }
}
