package com.esprit.microservice.produit.Produit.Repository;

import com.esprit.microservice.produit.Produit.Entity.Categorie;
import com.esprit.microservice.produit.Produit.Entity.Produit;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProduitRepository extends JpaRepository<Produit, Long> {

    List<Produit> findByCategorie(Categorie categorie);
    List<Produit> findByActiveTrue();
}