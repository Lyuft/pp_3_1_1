package com.nikita.spring.mvc.pp_3_1_1.dao;



import com.nikita.spring.mvc.pp_3_1_1.model.User;
import org.springframework.data.jpa.repository.JpaRepository;


public interface UserRepository extends JpaRepository<User, Integer> {
}
