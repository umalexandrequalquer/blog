package com.just.blog.dtos;

import com.just.blog.model.Post;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
@Setter
@Getter
@NoArgsConstructor
public class PostDTO {
    private Long id;
    private String Post;
    private String Title;
    private String userName;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private boolean privatePost;

    public PostDTO(Post post) {
        this.id = post.getId();
        this.Post = post.getPost();
        this.createdAt = post.getCreatedAt();
        this.updatedAt = post.getUpdatedAt();
        this.privatePost = post.isPrivatePost();
        this.Title = post.getTitle();
        this.userName = post.getUserName();


    }



}
