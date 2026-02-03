package com.example.demo.repository;

import com.example.demo.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User,Long> {

    Long id(Long id);

    User findAllByEmail(String email);

    //Optional<User> findAllByPassword(String password);

    //Optional<User> findAllByEmail(String email);

    //   void delete(Long id);
}
