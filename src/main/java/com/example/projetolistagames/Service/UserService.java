package com.example.projetolistagames.Service;

import com.example.projetolistagames.Entity.User;
import com.example.projetolistagames.Enums.UserStatus;
import com.example.projetolistagames.Repository.UserNotFoundException;
import com.example.projetolistagames.Repository.UserRepository;
import com.example.projetolistagames.Repository.ValidationException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class UserService {
    @Autowired
    private UserRepository userRepository;

    public User save(User user) {
        if (user.getName() == null || user.getName().trim().isEmpty()) {
            throw new ValidationException("Nome é obrigatório");
        }

        if (user.getEmail() == null || user.getEmail().trim().isEmpty()) {
            throw new ValidationException("Email é obrigatório");
        }

        if (userRepository.findByEmail(user.getEmail()) != null) {
            throw new ValidationException("Email já cadastrado: " + user.getEmail());
        }
        if (user.getIdade() == null) {
            throw new ValidationException("Idade é obrigatória");
        }

        if (user.getIdade() < 18) {
            throw new ValidationException("Idade é menor que 18, não pode !");
        }


        // Data de criação já é setada automaticamente no construtor
        // Mas garantimos que dataInativo comece como null
        user.setDataInativo(null);
        user.setUserStatus(UserStatus.Bronze);

        return userRepository.save(user);
    }

    public List<User> listTodosUsuarios() {
        return userRepository.findAll();
    }

    public User buscarUsuarioPorID(Long id) {
        return userRepository.findById(id).orElseThrow(() -> new UserNotFoundException(id));
    }


    public void deleteById(Long id) {
        User user = userRepository.findById(id).orElseThrow(() -> new UserNotFoundException(id));
        userRepository.save(user);

    }

    public void inativar(Long id) {
        User user = userRepository.findById(id).orElseThrow(() -> new UserNotFoundException(id));
        user.setDataInativo(LocalDateTime.now());

        userRepository.save(user);
    }


    // TODO: ajustar a atualização somente de um registro e não validar a idade;
    public User update(Long id,User user) {

        User usuarioExistente = userRepository.findById(id).orElseThrow(() -> new UserNotFoundException(id));

        if(user.getName() != null) {
            usuarioExistente.setName(user.getName());
        }

        if(user.getEmail() == null && !user.getEmail().trim().isEmpty()) {
            usuarioExistente.setEmail(user.getEmail());
        }

        if(user.getPassword() != null && !user.getPassword().trim().isEmpty()) {
            usuarioExistente.setPassword(user.getPassword());
        }

        if (user.getIdade() != null) {
            // Valida idade >= 18
            usuarioExistente.setIdade(user.getIdade());
        }
        //usuarioExistente.setIdade(user.getIdade());

        if(user.getUserStatus() != null) {
            usuarioExistente.setUserStatus(user.getUserStatus());
        }
       return userRepository.save(usuarioExistente);

    }


}
