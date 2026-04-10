package br.com.luizxavier.poo1.user;

import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Data;

@Data
@Entity(name="tb_users")
public class UserModel {

    private String name;
    private String username;
    private String email;
    
    @Id
    @Column(unique = true)
    private String cpf;
    private String password;

    @CreationTimestamp
    private LocalDateTime createdAt;
    
}
