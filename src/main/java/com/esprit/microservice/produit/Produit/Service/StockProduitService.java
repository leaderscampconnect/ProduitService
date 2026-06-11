package com.esprit.microservice.produit.Produit.Service;

import com.esprit.microservice.produit.Produit.Entity.StockProduit;

import java.util.List;

public interface StockProduitService {

    List<StockProduit> getStockByProduit(Long idProduit);

    StockProduit modifierStock(Long id, StockProduit stockProduit);
}