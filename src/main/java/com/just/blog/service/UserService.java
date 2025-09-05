package com.just.blog.service;



import com.just.blog.dtos.UserDTO;
import com.just.blog.model.User;
import com.just.blog.repository.UserInterface;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.UUID;

@Service
public class UserService {

    @Autowired
    private UserInterface userInterface;

    public UserDTO findById(UUID id){
        Optional<User> userOptional = userInterface.findById(id);
        if(userOptional.isPresent()){
            User user = userOptional.get();
            return new UserDTO(user);
        }
        throw new RuntimeException("Usuario não encontrado");
    }

    public User createUser(UserDTO userDTO) {
        if(userDTO == null){
            throw new RuntimeException("Os campos não podem ser nulos");
        }
        User user = new User(userDTO);
       return userInterface.save(user);


    }
}
