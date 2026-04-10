package br.com.luizxavier.poo1.user;

import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/users")
public class UserController {

    private UserRepository userRepository;

    public void createUser(@RequestBody UserModel userModel) {  
        System.out.println(userModel.getName());
    }
        
}
