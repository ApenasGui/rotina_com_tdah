package com.apenasgui.rotina_com_tdah.Services;

import java.util.List;
import java.util.Optional;

import com.apenasgui.rotina_com_tdah.Entities.User;
import com.apenasgui.rotina_com_tdah.Repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    public List<User> findAll(){
        return userRepository.findAll();
    }

    public User findById(Long id){
        Optional<User> objetoUser = userRepository.findById(id);
        return objetoUser.get();
    }

    public User insert(User user){
        if(user.getPassword() == null || user.getPassword().length() < 6){
            throw new RuntimeException("Senha deve ser maior do que 6 caracteres");
        }

        if(!user.getPassword().matches(".*[0-9].*")){
            throw new RuntimeException("Senha deve conter pelo menos um número");
        }

        return userRepository.save(user);
    }
}
