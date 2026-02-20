// Controller atualizado
package com.example.projetolistagames.Controller;

import com.example.projetolistagames.Entity.User;
import com.example.projetolistagames.Service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {

    @Autowired
    private UserService userService;

    //Lista todos os usuários
    @GetMapping
    public ResponseEntity<List<User>> findAll() {
        return ResponseEntity.ok(userService.listTodosUsuarios());
    }

    //Lista por Id
    @GetMapping("/{id}")
    public ResponseEntity<User> findById(@PathVariable Long id) {
        User user = userService.buscarUsuarioPorID(id);
        return ResponseEntity.ok(user);
    }


    // cria o usuário no banco de dados
    @PostMapping
    public ResponseEntity<User> create(@RequestBody User user) {
        User savedUser = userService.save(user);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedUser);
    }

    //deleta o usuário do banco de dados, exemplo usuários a mais anos sem usar aplica uma lógica e retira todo mundo do banco de dados;
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        userService.deleteById(id);
        return ResponseEntity.noContent().build();
    }


    //Inativar, só inativo o usuário e não deleta do banco ex: jogadores há mais de 6 meses sem jogar;
    @DeleteMapping("/{id}/inativar")
    public ResponseEntity<Void> inativar(@PathVariable Long id) {
        userService.inativar(id);
        return ResponseEntity.ok().build();
    }

    //Atualiza os dados do usuário
    @PatchMapping("/{id}")
    public ResponseEntity<User> update(@PathVariable Long id, @RequestBody User user) {
        User updateUser = userService.update(id,user);
        return ResponseEntity.ok(updateUser);
    }

}