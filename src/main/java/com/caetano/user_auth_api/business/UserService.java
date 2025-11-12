package com.caetano.user_auth_api.business;

import com.caetano.user_auth_api.infrastructure.entities.User;
import com.caetano.user_auth_api.infrastructure.repository.UserRepository;
import static org.springframework.http.HttpStatus.NOT_FOUND;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class UserService {
    private final UserRepository repository;

    public UserService(UserRepository repository) {
        this.repository = repository;
    }

    public void saveUser(User user){
        repository.saveAndFlush(user);
    }

    public User findByEmail(String email){
        return repository.findByEmail(email).orElseThrow(
                () -> new ResponseStatusException(NOT_FOUND,"Email not found")
        );
}

public void deleteByEmail(String email){
        repository.deleteByEmail(email);
    }

    public void updateUserById(Integer id, User user){
        User userEnitity = repository.findById(id).orElseThrow(
                () -> new RuntimeException("User not found")
        );
        User updatedUser = User.builder()
                .email(user.getEmail() != null ? user.getEmail() : userEnitity.getEmail())
                .name(user.getName() != null ? user.getName() : userEnitity.getName())
                .phone(user.getPhone() != null ? user.getPhone() : userEnitity.getPhone())
                .address(user.getAddress() != null ? user.getAddress() : userEnitity.getAddress())
                .id(userEnitity.getId())
                .build();

        repository.saveAndFlush(updatedUser);
    }

}
