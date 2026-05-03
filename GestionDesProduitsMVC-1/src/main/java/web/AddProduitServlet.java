package web;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import models.Produit;
import services.ProduitService;
import services.ProduitServiceImpl;

public class AddProduitServlet extends HttpServlet {
    private static final ProduitService service = ProduitServiceImpl.getInstance();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String nom = req.getParameter("nom");
        String description = req.getParameter("description");
        Double prix = Double.parseDouble(req.getParameter("prix"));

        Produit p = new Produit(nom, description, prix);
        service.addProduit(p);

        resp.sendRedirect("listProduits");
    }
}