package com.esprit.microservice.produit.Produit.Service;

import com.esprit.microservice.produit.Produit.DTO.UserResponseDTO;

import java.util.List;

public interface UserCommunicationService {

    List<UserResponseDTO> getAllUsers();

    UserResponseDTO getUserById(Long id);

    UserResponseDTO getUserByEmail(String email);

    List<UserResponseDTO> getUsersByRole(String role);
}
