package com.example.user_service.service;

import com.example.user_service.entity.AdviceResponse;
import com.example.user_service.entity.UserEntity;
import com.example.user_service.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.Optional;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private WebClient webClient;

    @Autowired
    private WebClient.Builder webClientBuilder;

    public void saveUser(UserEntity user) {
        userRepository.save(user);
    }

    public Optional<UserEntity> getUserById(String id) {
        return userRepository.findById(id);
    }
    public UserEntity getUserByUsername(String username){
        return userRepository.findByUsername(username).orElse(null);
    }
    public void deleteUserById(String id){
        userRepository.deleteById(id);
    }

    @Transactional
    public void deleteUserByUsername(String username){
        webClientBuilder.build()
                .delete()
                .uri("http://journal-service/journals/user/" + username)
                .retrieve()
                .toBodilessEntity()
                .block();
        userRepository.deleteUserEntityByUsername(username);
    }

    public String greetings(String username){
        AdviceResponse[] adviceRespond = webClient.get()
                .accept(MediaType.APPLICATION_JSON)
                .retrieve()
                .bodyToMono(AdviceResponse[].class)
                .block();
        if(adviceRespond!=null){
            return "Hello, " + username + "! Here's an advice for you: " + adviceRespond[0].getQ();
        }
        return "Hello, " + username;
    }
}
