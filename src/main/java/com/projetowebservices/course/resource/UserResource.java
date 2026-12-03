package com.projetowebservices.course.resource;


import com.projetowebservices.course.entities.User;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

//RESPONDE AO CAMINHO USERS EX LOCALHOST:8080/USERS
@RestController
@RequestMapping(value = "/users")//CRIA A REQUISIÇÃO
public class UserResource {

    //PUXA A RESPOSTA DA REQUISIÇÃO
    @GetMapping
    public ResponseEntity<User> findAll(){
        User u = new User(1L,"Kaua","kauapaludo2@gmail.com","54981341037","kaverin");
        return ResponseEntity.ok().body(u);
    }
}
