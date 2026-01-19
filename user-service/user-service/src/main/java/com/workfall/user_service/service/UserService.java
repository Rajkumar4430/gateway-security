package com.workfall.user_service.service;

import com.workfall.securitylib.Role;
import com.workfall.user_service.dto.UserReq;
import com.workfall.user_service.dto.UserResponse;
import com.workfall.user_service.entity.User;
import com.workfall.user_service.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    public UserResponse create(UserReq req) {
        User user = new User();
        user.setEmail(req.getEmail());
        user.setName(req.getName());
        user.setPassword(req.getPassword());
        user.setRoles(List.of(Role.USER.name())); //setting role to USER by default

        userRepository.save(user);

        UserResponse response = new UserResponse();
        response.setId(user.getId());
        response.setName(user.getName());
        response.setEmail(user.getEmail());

        return response;
    }

    public User findByName(String name) {
        return userRepository.findByName(name)
                .orElseThrow(() -> new RuntimeException("user NOt found"));
    }

    public List<UserResponse> getAllusers() {
        return userRepository.findAll().stream().map(user -> {
            UserResponse response = new UserResponse();
            response.setId(user.getId());
            response.setName(user.getName());
            response.setEmail(user.getEmail());
            return response;
        }).toList();
    }
}
