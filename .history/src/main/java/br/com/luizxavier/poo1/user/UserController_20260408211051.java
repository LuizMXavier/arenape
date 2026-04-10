package br.com.luizxavier.poo1.user;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/users")
public class UserController {
    
    @Autowired
    private UserRepository userRepository;

    @PostMapping("/")
    public UserModel createUser(@RequestBody UserModel userModel) {
        var cpf =  this.userRepository.findByCpf(userModel.getCpf());
        
        if (cpf != null) {
            system.out.println("CPF já cadastrado");
             return null;
            
        }

        var userCreated = this.userRepository.save(userModel);
        return userCreated;
    }
        
}
