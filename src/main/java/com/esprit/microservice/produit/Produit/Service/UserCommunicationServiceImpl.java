package com.esprit.microservice.produit.Produit.Service;

import com.esprit.microservice.produit.Produit.Client.UserServiceClient;
import com.esprit.microservice.produit.Produit.DTO.UserResponseDTO;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserCommunicationServiceImpl implements UserCommunicationService {

    private final UserServiceClient userServiceClient;

    public UserCommunicationServiceImpl(UserServiceClient userServiceClient) {
        this.userServiceClient = userServiceClient;
    }

    @Override
    public List<UserResponseDTO> getAllUsers() {
        return userServiceClient.getAllUsers();
    }

    @Override
    public UserResponseDTO getUserById(Long id) {
        return userServiceClient.getUserById(id);
    }

    @Override
    public UserResponseDTO getUserByEmail(String email) {
        return userServiceClient.getUserByEmail(email);
    }

    @Override
    public List<UserResponseDTO> getUsersByRole(String role) {
        return userServiceClient.getUsersByRole(role);
    }
}
