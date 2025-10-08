package com.formula.auth.repository;

import com.formula.auth.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;


public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmail(String email);
    Optional<User> findByCpf(String cpf);
    Optional<User> findByPhone(String phone);
    Optional<User> findByCpfOrPhone(String cpf, String phone);
}
