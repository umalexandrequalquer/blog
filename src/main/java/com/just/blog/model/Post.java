package com.just.blog.model;


import com.just.blog.dtos.PostDTO;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "Post_TB")
public class Post {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private Long id;
    @Column(name = "Post", columnDefinition = "TEXT")
    private String Post;
    private String Title;
    private String userName;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private boolean privatePost;
    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    public Post(PostDTO postDTO) {
        this.Title = postDTO.getTitle();
        this.userName = postDTO.getUserName();
        this.Post = postDTO.getPost();
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
        this.privatePost = postDTO.isPrivatePost();
    }


}
