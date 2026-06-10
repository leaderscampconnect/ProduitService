package com.esprit.microservice.produit.Produit.Service;

import com.esprit.microservice.produit.Produit.Entity.Categorie;
import com.esprit.microservice.produit.Produit.Entity.Produit;
import com.esprit.microservice.produit.Produit.Entity.StockProduit;
import com.esprit.microservice.produit.Produit.Repository.ProduitRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ProduitServiceImpl implements ProduitService {

    private final ProduitRepository produitRepository;

    public ProduitServiceImpl(ProduitRepository produitRepository) {
        this.produitRepository = produitRepository;
    }

    @Override
    public Produit ajouterProduit(Produit produit) {
        lierEtValiderStocks(produit);
        return produitRepository.save(produit);
    }

    @Override
    public List<Produit> getAllProduits() {
        return produitRepository.findAll();
    }

    @Override
    public Produit getProduitById(Long id) {
        return produitRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Produit non trouvé avec id : " + id));
    }

  @Override
public Produit updateProduit(Long id, Produit produit) {

    Produit existing = getProduitById(id);

    existing.setNom(produit.getNom());
    existing.setDescription(produit.getDescription());
    existing.setPrix(produit.getPrix());
    existing.setStock(produit.getStock());
    existing.setCategorie(produit.getCategorie());
    existing.setActive(produit.isActive());

  
    return produitRepository.save(existing);
}

    @Override
    public void deleteProduit(Long id) {
        produitRepository.deleteById(id);
    }

    @Override
    public List<Produit> getProduitsByCategory(Categorie categorie) {
        return produitRepository.findByCategorie(categorie);
    }

    @Override
    public void desactiverProduit(Long id) {
        Produit produit = getProduitById(id);
        produit.setActive(false);
        produitRepository.save(produit);
    }

    @Override
    public void activerProduit(Long id) {
        Produit produit = getProduitById(id);
        produit.setActive(true);
        produitRepository.save(produit);
    }

    private void lierEtValiderStocks(Produit produit) {
        if (produit.getStocks() == null) {
            produit.setStocks(new ArrayList<>());
        }

        for (StockProduit stock : produit.getStocks()) {
            stock.setProduit(produit);
        }

        validerStocks(produit);
    }

    private void validerStocks(Produit produit) {

        if (produit.getCategorie() == Categorie.VETEMENT) {
            if (produit.getStocks() == null || produit.getStocks().isEmpty()) {
                throw new RuntimeException("Au moins une taille avec stock est obligatoire pour un vêtement");
            }

            int total = 0;

            for (StockProduit stock : produit.getStocks()) {
                if (stock.getTaille() == null || stock.getTaille().isBlank()) {
                    throw new RuntimeException("La taille est obligatoire pour un vêtement");
                }

                if (stock.getStock() <= 0) {
                    throw new RuntimeException("Le stock doit être supérieur à 0 pour chaque taille");
                }

                stock.setPointure(null);
                stock.setProduit(produit);
                total += stock.getStock();
            }

            produit.setStock(total);
            return;
        }

        if (produit.getCategorie() == Categorie.CHAUSSURE) {
            if (produit.getStocks() == null || produit.getStocks().isEmpty()) {
                throw new RuntimeException("Au moins une pointure avec stock est obligatoire pour une chaussure");
            }

            int total = 0;

            for (StockProduit stock : produit.getStocks()) {
                if (stock.getPointure() == null) {
                    throw new RuntimeException("La pointure est obligatoire pour une chaussure");
                }

                if (stock.getStock() <= 0) {
                    throw new RuntimeException("Le stock doit être supérieur à 0 pour chaque pointure");
                }

                stock.setTaille(null);
                stock.setProduit(produit);
                total += stock.getStock();
            }

            produit.setStock(total);
            return;
        }

        // Catégories simples : TENTE / RECHAUD / CUISINE / etc.
        produit.setStocks(new ArrayList<>());

        if (produit.getStock() <= 0) {
            throw new RuntimeException("Le stock est obligatoire pour cette catégorie");
        }
    }
}
