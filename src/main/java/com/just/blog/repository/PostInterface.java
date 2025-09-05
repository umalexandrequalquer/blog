package com.just.blog.repository;

import com.just.blog.model.Post;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface  PostInterface extends JpaRepository<Post,Long> {
    long countByUser_Id(UUID userId);

}
