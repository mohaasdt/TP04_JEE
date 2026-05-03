package web;

import java.io.IOException;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import models.Produit;
import services.ProduitService;
import services.ProduitServiceImpl;

public class ListProduitServlet extends HttpServlet {
    private static final ProduitService service = ProduitServiceImpl.getInstance();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String idParam = req.getParameter("idProduit");
        List<Produit> liste;

        if (idParam != null && !idParam.isEmpty()) {
            try {
                Long id = Long.parseLong(idParam);
                Produit p = service.getProduitById(id);
                if (p != null) {
                    liste = java.util.Arrays.asList(p);
                } else {
                    liste = service.getAllProduits();
                }
            } catch (NumberFormatException e) {
                liste = service.getAllProduits();
            }
        } else {
            liste = service.getAllProduits();
        }

        req.setAttribute("listeProduits", liste);
        req.getRequestDispatcher("index.jsp").forward(req, resp);
    }
}