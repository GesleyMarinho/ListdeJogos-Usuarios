package com.example.projetolistagames.Entity;


import com.example.projetolistagames.Enums.UserStatus;
import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.*;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.Objects;

@Entity
@Table(name = "tabela_users")
public class User implements Serializable {

    @Serial
    private static final Long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String email;
    private String password;
    private Integer idade;
    @Column(name = "data_criacao")
    @JsonFormat(pattern = "dd/MM/yyyy HH:mm")
    private LocalDateTime dataCriacaoUser;
    @Column(name = "data_inativo")
    @JsonFormat(pattern = "dd/MM/yyyy HH:mm")
    private LocalDateTime dataInativo;

    @Enumerated(EnumType.STRING)
    private UserStatus  userStatus;

    public User() {
    }

    public User(String name, String email, String password, UserStatus userStatus, int idade) {
        this.name = name;
        this.email = email;
        this.password = password;
        this.userStatus = userStatus;
        this.dataCriacaoUser = LocalDateTime.now();
        this.dataInativo = null;
        this.idade = idade;
    }


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Integer getIdade() {
        return idade;
    }

    public void setIdade(Integer idade) {
        this.idade = idade;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public LocalDateTime getDataCriacaoUser() {
        return dataCriacaoUser;
    }

    public void setDataCriacaoUser(LocalDateTime dataCriacaoUser) {
        this.dataCriacaoUser = dataCriacaoUser;
    }

    public LocalDateTime getDataInativo() {
        return dataInativo;
    }

    public void setDataInativo(LocalDateTime dataInativo) {
        this.dataInativo = dataInativo;
    }

    public UserStatus getUserStatus() {
        return userStatus;
    }

    public void setUserStatus(UserStatus userStatus) {
        this.userStatus = userStatus;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        User user = (User) o;
        return id == user.id;
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }
}
