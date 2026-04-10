package br.com.luizxavier.poo1.user;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/users")
public class UserController {
    
    @Autowired
    private UserRepository userRepository;

    @PostMapping("/")
    public UserController(@Request UserRepository userRepository) {
        var userCreated = this.userRepository.save(UserModel);
    }
        
}
