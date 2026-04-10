package br.com.luizxavier.poo1.user;

import lombok.Data;

@Data
@Ent
public class UserModel {

    private String name;
    private String email;
    private String cpf;
    private String password;
    
}
