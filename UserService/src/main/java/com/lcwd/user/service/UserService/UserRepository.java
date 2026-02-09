package com.lcwd.user.service.UserService;

import com.lcwd.user.service.UserService.Entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User,String> {
}

