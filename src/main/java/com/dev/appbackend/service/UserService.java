package com.dev.appbackend.service;

import com.dev.appbackend.entity.UserEntity;
import com.dev.appbackend.repository.UserRepository;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final UserRepository userRepository;

    UserService(UserRepository userRepository){
        this.userRepository = userRepository;
    }

    public UserEntity registerUser(UserEntity req){
        UserEntity res = userRepository.save(req);
        return res;
    }

    public UserEntity deleteUser(Long id){
        UserEntity res = userRepository.findById(id).orElse(null);
        if(res!=null){
            userRepository.delete(res);
            return res;
        }
        return res;
    }
}
