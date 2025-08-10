package com.vamsi.UserService.Repository;

//import com.example.user.entity.User;
import com.vamsi.UserService.Model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {}

