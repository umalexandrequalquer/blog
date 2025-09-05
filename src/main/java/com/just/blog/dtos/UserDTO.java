package com.just.blog.dtos;

import com.just.blog.model.Post;
import com.just.blog.model.User;
import lombok.*;

import java.util.List;
import java.util.UUID;
@Setter
@Getter
@NoArgsConstructor
public class UserDTO {
    private UUID id;
    private String username;
    private String password;
    private String email;
    private List<Post> posts;



    public UserDTO(User user) {
        this.id = user.getId();
        this.username = user.getUsername();
        this.password = user.getPassword();
        this.email = user.getEmail();
    }

}
