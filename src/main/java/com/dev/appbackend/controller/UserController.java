package com.dev.appbackend.controller;

import com.dev.appbackend.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.dev.appbackend.entity.UserEntity;

import java.util.Map;

@RestController
@RequestMapping("/api")
public class UserController {

    private final UserService userService;

    UserController(UserService userService){
        this.userService = userService;
    }

    @PostMapping("/user/register")
    public ResponseEntity<UserEntity> registerUser(@RequestBody UserEntity req){
        UserEntity res = userService.registerUser(req);
        return ResponseEntity.ok(res);
    }

    @DeleteMapping("/user/delete/{id}")
    public ResponseEntity<Map<String, ?>> deleteUser(@PathVariable Long id){
        UserEntity res = userService.deleteUser(id);
        if(res==null){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("error", "User doesn't exists."));
        }
        return ResponseEntity.status(HttpStatus.OK).body(Map.of("responseData", res));
    }
}
