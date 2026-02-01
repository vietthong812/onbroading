package com.example.user_service.controller;

import com.example.user_service.entity.UserCreateRequest;
import com.example.user_service.entity.UserEntity;
import com.example.user_service.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.Getter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
@Tag(name = "User Controller", description = "APIs for managing user account")
public class UserController {


    @Autowired
    private UserService userService;

    @Operation(summary = "Get user by username", description = "Retrieve user information by username")
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "User retrieved successfully",
                    content = @Content(schema = @Schema(implementation = UserEntity.class))
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "User not found"
            )
    })
    @GetMapping("/{username}")
    public ResponseEntity<?> getUserByUsername(@PathVariable String username){
        UserEntity user = userService.getUserByUsername(username);
        if(user!=null){
            return new ResponseEntity<>(user, HttpStatus.OK);
        }
        return new ResponseEntity<>("User not found", HttpStatus.NOT_FOUND);
    }

    @Operation(summary = "Create user", description = "Create user")
    @PostMapping
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "201",
                    description = "User created successfully",
                    content = @Content(schema = @Schema(implementation = UserEntity.class))
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Bad request, user creation failed"
            )
    })
    public ResponseEntity<?> createUser(@RequestBody UserCreateRequest newUser){
        try{
            UserEntity user = UserEntity.builder()
                    .username(newUser.getUsername())
                    .phone(newUser.getPhone())
                    .build();
            userService.saveUser(user);
            return new ResponseEntity<>(newUser, HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.BAD_REQUEST);
        }

    }



    @Operation(summary = "Delete user", description = "Delete user")
    @DeleteMapping("/{username}")
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "201",
                    description = "User deleted successfully"
            ),
    })
    public ResponseEntity<?> deleteUser(@PathVariable String username){
        userService.deleteUserByUsername(username);
        return new ResponseEntity<>(HttpStatus.OK);
    }

    @Operation(summary = "Update user", description = "Updates user's information")
    @PutMapping("/{username}")
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "201",
                    description = "User deleted successfully"
            ),
    })
    public ResponseEntity<?> updateUser(@RequestBody UserCreateRequest newUser,@PathVariable String username){
        UserEntity oldUser = userService.getUserByUsername(username);
        oldUser.setUsername(newUser.getUsername());
        oldUser.setPhone(newUser.getPhone());
        userService.saveUser(oldUser);
        return new ResponseEntity<>(HttpStatus.OK);
    }
    @Operation(summary = "Greet user", description = "Returns a greeting message for the user")
    @GetMapping("/greet/{username}")
    public String greeting(@PathVariable String username){
        return userService.greetings(username);
    }


}
