package com.example.projetolistagames.Repository;

public class UserNotFoundException extends RuntimeException{

    /*public UserNotFoundException(String message) {
        super(message);
    }*/

    public UserNotFoundException(Long id) {
        super(String.format("Usuário com o id: " + id +" não encontrado"));
    }

}
