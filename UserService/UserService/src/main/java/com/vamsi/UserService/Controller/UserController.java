package com.vamsi.UserService.Controller;

import com.vamsi.UserService.Model.User;
import com.vamsi.UserService.Service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {
    private final UserService userService;
    public UserController(UserService userService){ this.userService = userService; }

    @GetMapping
    public List<User> list(){ return userService.listAll(); }

    @GetMapping("/{id}")
    public ResponseEntity<User> get(@PathVariable Long id){
        User u = userService.getById(id);
        return u==null ? ResponseEntity.notFound().build() : ResponseEntity.ok(u);
    }

    @PostMapping
    public User create(@RequestBody User u){ return userService.save(u); }
}
