package com.projetowebservices.course.resource;


import com.projetowebservices.course.entities.User;
import com.projetowebservices.course.services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

//RESPONDE AO CAMINHO USERS EX LOCALHOST:8080/USERS
@RestController
@RequestMapping(value = "/users")//CRIA A REQUISIÇÃO
public class UserResource {

    @Autowired
    private UserService service;

    //PUXA A RESPOSTA DA REQUISIÇÃO
    @GetMapping
    public ResponseEntity<List<User>> findAll(){
        List<User> list = service.findAll();
        return ResponseEntity.ok().body(list);
    }

    @GetMapping(value = "/{id}")
    public ResponseEntity<User>findById(@PathVariable Long id){
        User obj = service.findById(id);
        return ResponseEntity.ok().body(obj);
    }
}
