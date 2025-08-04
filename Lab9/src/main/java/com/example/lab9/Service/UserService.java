package com.example.lab9.Service;

import com.example.lab9.Model.User;
import com.example.lab9.Repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    public void addUser(User user){
        userRepository.save(user);
    }

    public List<User> getAllUsers(){
        return userRepository.findAll();
    }

    public Boolean deleteUser(Integer id){
        User oldUser = userRepository.getById(id);

        if(oldUser == null){
            return false;
        }
        userRepository.delete(oldUser);
        return true;
    }

    public Boolean updateUser(Integer id, User user){
        User oldUser = userRepository.getById(id);

        if(oldUser == null){
            return false;
        }
        oldUser.setName(user.getName());
        oldUser.setEmail(user.getEmail());
        oldUser.setAge(user.getAge());
        oldUser.setPassword(user.getPassword());
        oldUser.setRole(user.getRole());

        userRepository.save(oldUser);

        return true;

    }

}
