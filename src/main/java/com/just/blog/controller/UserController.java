package com.just.blog.controller;


import com.just.blog.dtos.UserDTO;
import com.just.blog.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/user/")
public class UserController {

    @Autowired
    private UserService userservice;

    @GetMapping("id")
    public UserDTO findUserByUsername(@RequestParam("id") UUID id) {
        return userservice.findById(id);
    }

    @PostMapping("/create")
    public ResponseEntity<String> saveUser(@RequestBody UserDTO userDTO) {
        userservice.createUser(userDTO);
        return ResponseEntity.ok().body("Usuario criado");
    }

}
