package com.esprit.microservice.produit.Produit.Client;

import com.esprit.microservice.produit.Produit.DTO.UserResponseDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@FeignClient(name = "user-service", path = "/api/users")
public interface UserServiceClient {

    @GetMapping
    List<UserResponseDTO> getAllUsers();

    @GetMapping("/{id}")
    UserResponseDTO getUserById(@PathVariable("id") Long id);

    @GetMapping("/email/{email}")
    UserResponseDTO getUserByEmail(@PathVariable("email") String email);

    @GetMapping("/role/{role}")
    List<UserResponseDTO> getUsersByRole(@PathVariable("role") String role);
}
