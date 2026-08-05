package com.student.service;

import com.student.dto.UserDTO;
import com.student.entity.Role;
import com.student.entity.User;
import com.student.repository.UserRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl  implements UserService{

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private ModelMapper modelMapper;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public UserDTO registerUser(UserDTO userDTO){

        if(userRepository.findByEmail(userDTO.getEmail()).isPresent()){
            throw new RuntimeException("Email already exists");
        }
// DTO ->Entity
        User user = modelMapper.map(userDTO,User.class);
// Encrypt password
        user.setPassword(passwordEncoder.encode(userDTO.getPassword()));


        if(user.getRole()==null){
            user.setRole(Role.STUDENT);
        }

        User savedUser = userRepository.save(user);

//        User saveUser = userRepository.save(user);
        return modelMapper.map(savedUser,UserDTO.class);
    }
}
