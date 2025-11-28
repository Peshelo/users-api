package com.example.demo.Users;


import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.apache.catalina.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UsersService {

    private final UsersRepository usersRepository;

    private final com.example.demo.configuration.RestTemplateConfig restTemplateConfig;


//    private List<Users> getUsers(){
//        return usersRepository.findAll();
//    }

    public Users getUserById(Long id) {
        Users user =  usersRepository.findById(id).get();
        return user;
    }

    public List<Users> getUsers() {
                return usersRepository.findAll();
    }


    public Users createUser(Users user) {
        Users users = usersRepository.save(user);
        return users;
    }

    public void deleteUser(Long id) {
        Users user = usersRepository.findById(id).get();
        if(usersRepository.existsById(id)){
            usersRepository.deleteById(id);
        }else{

        }
    }

    public Users updateUser(Users users) {
        Users user = usersRepository.save(users);
        return user;
    }

    public List<Users> getConsumeUsers() {
        String url = "http://localhost:8080/users";

        // Use exchange() with ParameterizedTypeReference to handle generic types like List<Users>
        ResponseEntity<List<Users>> response = restTemplateConfig.restTemplate().exchange(
                url,
                HttpMethod.GET,
                null, // No request entity for a GET request
                new ParameterizedTypeReference<List<Users>>() {
                }
        );

        return response.getBody();
    }
}
