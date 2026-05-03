package dao;

import java.util.ArrayList;
import java.util.List;
import models.Produit;

public class ProduitDAOImpl implements ProduitDAO {
    private List<Produit> produits = new ArrayList<>();

    public ProduitDAOImpl() {
        // Initialisation avec quelques produits
        init();
    }

    public void init() {
        addProduit(new Produit("PC 1", "Sony Vaio 1", 7000.0));
        addProduit(new Produit("PC 2", "Sony Vaio 2", 6000.0));
        addProduit(new Produit("PC 3", "Sony Vaio 3", 8000.0));
    }

    @Override
    public void addProduit(Produit p) {
        p.setIdProduit((long) (produits.size() + 1));
        produits.add(p);
    }

    @Override
    public void deleteProduit(Long id) {
        Produit p = getProduitById(id);
        if (p != null) {
            produits.remove(p);
        }
    }

    @Override
    public Produit getProduitById(Long id) {
        for (Produit p : produits) {
            if (p.getIdProduit().equals(id)) {
                return p;
            }
        }
        return null;
    }

    @Override
    public List<Produit> getAllProduits() {
        return produits;
    }

    @Override
    public void updateProduit(Produit p) {
        for (int i = 0; i < produits.size(); i++) {
            if (produits.get(i).getIdProduit().equals(p.getIdProduit())) {
                produits.get(i).setNom(p.getNom());
                produits.get(i).setDescription(p.getDescription());
                produits.get(i).setPrix(p.getPrix());
                break;
            }
        }
    }
}