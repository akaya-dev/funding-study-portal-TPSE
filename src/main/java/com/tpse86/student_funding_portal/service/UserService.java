package com.tpse86.student_funding_portal.service;

import com.tpse86.student_funding_portal.dto.CreateUserRequest;
import com.tpse86.student_funding_portal.dto.UserResponse;

import com.tpse86.student_funding_portal.exception.NotFoundException;

import com.tpse86.student_funding_portal.model.AppUser;

import com.tpse86.student_funding_portal.repository.AppUserRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class UserService {

    private final AppUserRepository userRepository;

    public UserService(AppUserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Transactional
    public UserResponse create(CreateUserRequest request) {
        AppUser user = new AppUser();
        user.setTuId(request.tuId());
        user.setEmail(request.email());
        user.setName(request.name());
        user.setSurname(request.surname());
        user.setRole(request.role());
        return UserResponse.from(userRepository.save(user));
    }

    @Transactional(readOnly = true)
    public List<UserResponse> findAll() {
        return userRepository.findAll().stream().map(UserResponse::from).toList();
    }

    @Transactional(readOnly = true)
    public UserResponse findById(Long id) {
        return userRepository.findById(id)
                .map(UserResponse::from)
                .orElseThrow(() -> new NotFoundException("No user with id " + id));
    }
}