package com.example.crudBackend.service;

import com.example.crudBackend.entity.Users;
import com.example.crudBackend.repository.UsersRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class CustomUserDetailsService implements UserDetailsService {
    UsersRepository usersRepository;

    @Autowired
    CustomUserDetailsService(UsersRepository usersRepository){
        this.usersRepository=usersRepository;
    }
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Users user = usersRepository.findUsersByUserName(username);
        if(user==null){
            throw new UsernameNotFoundException("NOT FFOUND");
        }
        return new org.springframework.security.core.userdetails.User(user.getUsername(),user.getPassword(), List.of());
    }
}
