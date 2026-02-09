package com.lcwd.user.service.UserService.Controller;

import com.lcwd.user.service.UserService.Entity.User;
import com.lcwd.user.service.UserService.Service.Impl.UserServiceImpl;
import com.lcwd.user.service.UserService.Service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/micro")
public class UserController {
    private UserService userServiceImpl;

    public UserController(UserService userServiceImpl) {
        this.userServiceImpl = userServiceImpl;
    }

    @PostMapping("/add")
    public ResponseEntity<User> add(@RequestBody User user){
         User created=userServiceImpl.createUser(user);
         return new ResponseEntity<>(created,HttpStatus.CREATED);
    }

    @GetMapping("/getAll")
    public ResponseEntity<List<User>> getallUser(){
       List<User> user1= userServiceImpl.getAllUsers();
         return ResponseEntity.ok(user1);
    }

    @GetMapping("/{userId}")
    public ResponseEntity<User> getsinglerecord(@PathVariable String userId){
             User user2 = userServiceImpl.getUser(userId);
             return ResponseEntity.ok(user2);
    }

    @DeleteMapping("/delete/{userId}")
    public ResponseEntity<String> deletesinglerecord(@PathVariable String userId){
        userServiceImpl.deleteUser(userId);
        return ResponseEntity.ok("user deleteed successfully");
    }

    @PutMapping("/put/{userId}")
    public ResponseEntity<User> updatedata(@PathVariable String userId ,@RequestBody User user)
    {
             User user3= userServiceImpl.updateUser(userId,user);
             return ResponseEntity .ok(user3);

    }
}
