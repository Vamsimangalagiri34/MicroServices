package com.vamsi.UserService.Service;

import com.vamsi.UserService.Model.User;
import com.vamsi.UserService.Repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {
    private final UserRepository repo;
    public UserService(UserRepository repo){this.repo = repo;}
    public User save(User u){ return repo.save(u); }
    public List<User> listAll(){ return repo.findAll(); }
    public User getById(Long id){ return repo.findById(id).orElse(null); }
}
