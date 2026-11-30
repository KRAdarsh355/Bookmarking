package com.mashup.exam.Repository;


import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import com.mashup.exam.Model.User;

public interface UserRepo extends JpaRepository<User, Long> {

    boolean existsByUsername(String username);
    
    Optional<User> findByUsername(String username);

}
