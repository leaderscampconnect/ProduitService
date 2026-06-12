package com.esprit.microservice.produit.Produit.Controller;

import com.esprit.microservice.produit.Produit.DTO.UserResponseDTO;
import com.esprit.microservice.produit.Produit.Service.UserCommunicationService;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/produits/user-service")
@CrossOrigin(origins = "http://localhost:4200")
public class UserCommunicationController {

    private final UserCommunicationService userCommunicationService;

    public UserCommunicationController(UserCommunicationService userCommunicationService) {
        this.userCommunicationService = userCommunicationService;
    }

    @GetMapping("/users")
    public List<UserResponseDTO> getAllUsers() {
        return userCommunicationService.getAllUsers();
    }

    @GetMapping("/users/{id}")
    public UserResponseDTO getUserById(@PathVariable Long id) {
        return userCommunicationService.getUserById(id);
    }

    @GetMapping("/users/email/{email}")
    public UserResponseDTO getUserByEmail(@PathVariable String email) {
        return userCommunicationService.getUserByEmail(email);
    }

    @GetMapping("/users/role/{role}")
    public List<UserResponseDTO> getUsersByRole(@PathVariable String role) {
        return userCommunicationService.getUsersByRole(role);
    }
}
