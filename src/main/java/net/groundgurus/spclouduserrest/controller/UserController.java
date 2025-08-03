package net.groundgurus.spclouduserrest.controller;

import net.groundgurus.spclouduserrest.model.User;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/users")
public class UserController {
    @GetMapping("{id}")
    public User getUser(@PathVariable Long id) {
        return new User(id, "User-" + id);
    }
}
