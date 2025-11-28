package com.example.demo.Users;


import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import org.apache.catalina.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
//@RequestMapping("/users")
public class UsersController {

//    @Autowired
    private final UsersService usersService;


    public UsersController(UsersService usersService) {
        this.usersService = usersService;
    }


    @GetMapping("/users")
    private List<Users> getUsers(){
        //         List<Users> ResponseEntity;
        return usersService.getUsers();
    }

    @GetMapping("/users/{id}")
    private ResponseEntity<Users> getUserById(@PathVariable Long id){
        return ResponseEntity.status(HttpStatus.OK).body(usersService.getUserById(id));
    }

    @DeleteMapping("/users/{id}")
    private void deleteUser(@PathVariable Long id){
        try{

            usersService.deleteUser(id);

        }catch(Exception e){
            e.printStackTrace();
        }
    }

    @PutMapping("/users/{id}")
    private ResponseEntity<Users> updateUser(@RequestBody Users users,@PathVariable Long id){
        Users user = usersService.updateUser(users);
        return ResponseEntity.ok(user);
    }

    @PostMapping("/add-user")
    private ResponseEntity<Users> saveUser(@RequestBody Users user){
        try {
            usersService.createUser(user);
        }catch (Exception e){

            ResponseEntity.badRequest().build();
        }
        return ResponseEntity.status(HttpStatus.CREATED).build();

    }


//    Access using rest template using endpoint /users
    @GetMapping("/access-users")
    public List<Users> getConsumeUsers(){
        return usersService.getConsumeUsers();
    }
}
