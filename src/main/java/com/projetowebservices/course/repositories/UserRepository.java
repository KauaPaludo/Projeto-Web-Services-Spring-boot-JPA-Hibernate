package com.projetowebservices.course.repositories;

import com.projetowebservices.course.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {


}
