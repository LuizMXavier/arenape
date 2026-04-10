package br.com.luizxavier.poo1.user;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/users")
public class UserController {
    public void createUser(@RequestB UserModel userModel) {
}
