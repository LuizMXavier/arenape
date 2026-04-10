package br.com.luizxavier.poo1.user;

import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Data;

@Data
@Entity(name="users")
public class UserModel {

    private String name;
    private String email;
    
    @Id
    @Colu
    private String cpf;
    private String password;

    @CreationTimestamp
    private LocalDateTime createdAt;
    
}
