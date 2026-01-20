package com.sunidhi.databasedemo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.sunidhi.databasedemo.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {
}
