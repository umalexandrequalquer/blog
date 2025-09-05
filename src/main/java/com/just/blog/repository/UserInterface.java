package com.just.blog.repository;

import com.just.blog.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface UserInterface extends JpaRepository<User, UUID> {
}
