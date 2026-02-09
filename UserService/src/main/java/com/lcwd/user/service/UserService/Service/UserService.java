package com.lcwd.user.service.UserService.Service;


import com.lcwd.user.service.UserService.Entity.User;

import java.util.List;

public interface UserService {

    User createUser(User user);

    List<User> getAllUsers();

    User getUser(String userId);

    void deleteUser(String userId);

    User updateUser(String userId,User user);


}
