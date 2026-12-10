package com.projetowebservices.course.config;

import com.projetowebservices.course.entities.Category;
import com.projetowebservices.course.entities.OrderStatus;
import com.projetowebservices.course.entities.Pedido;
import com.projetowebservices.course.entities.User;
import com.projetowebservices.course.repositories.CategoryRepository;
import com.projetowebservices.course.repositories.PedidoRepository;
import com.projetowebservices.course.repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

import java.time.Instant;
import java.util.Arrays;

@Configuration
@Profile("test")
public class TestConfig implements CommandLineRunner {

    @Autowired //Injeção de dependencia
    private UserRepository userRepository;

    @Autowired
    private PedidoRepository pedidoRepository;

    @Autowired
    private CategoryRepository categoryRepository;

    @Override
    public void run(String... args) throws Exception {

        User u1 = new User(null, "Maria Brown", "maria@gmail.com", "988888888", "123456");
        User u2 = new User(null, "Alex Green", "alex@gmail.com", "977777777", "123456");

        Pedido p1 = new Pedido(null, Instant.parse("2026-10-20T19:53:07Z"),u1, OrderStatus.WAITING_PAYMENT);
        Pedido p2 = new Pedido(null, Instant.parse("2026-10-20T16:53:07Z"),u2, OrderStatus.DELIVERED);
        Pedido p3 = new Pedido(null, Instant.parse("2026-10-21T18:53:07Z"),u1, OrderStatus.CANCELED);

        Category c1 = new Category(null,"PC");
        Category c2 = new Category(null,"TECLADO");

        userRepository.saveAll(Arrays.asList(u1,u2));
        pedidoRepository.saveAll(Arrays.asList(p1,p2,p3));
        categoryRepository.saveAll(Arrays.asList(c1,c2));
    }
}
