package br.com.luizxavier.poo1.user;

import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<UserModel, String> {

    UserModel findByCpf(String cpf);
    UserModel findByUsername(String username);

}
