package com.app.ecom.controller;

import com.app.ecom.dto.UserRequest;
import com.app.ecom.dto.UserResponse;
import com.app.ecom.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;


    @GetMapping
    public List<UserResponse> getAllUsers(){
        return userService.fetchAllUsers();
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserResponse> getUserById(@PathVariable Long id){

        return userService.getUserById(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<String> updateUserById(@PathVariable Long id, @RequestBody UserRequest updateUserRequest){
        boolean updated = userService.updateUserById(updateUserRequest, id);

        if (updated) return ResponseEntity.ok("User updated successfully");

        return ResponseEntity.notFound().build();
    }

    @PostMapping
    public String createUser(@RequestBody UserRequest userRequest){
        userService.createUser(userRequest);
        return "User added successfully.";
    }
}
