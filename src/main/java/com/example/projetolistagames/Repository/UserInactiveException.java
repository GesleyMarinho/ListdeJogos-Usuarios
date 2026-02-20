package com.example.projetolistagames.Repository;

public class UserInactiveException extends RuntimeException {
    public UserInactiveException(String messagem) {
        super(messagem);
    }
    public String UserInactiveException(Long id) {
        return "Usuário com o ID: "+ id+" está inativo";
    }
}
