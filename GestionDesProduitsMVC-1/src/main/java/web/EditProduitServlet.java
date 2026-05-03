package web;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import models.Produit;
import services.ProduitService;
import services.ProduitServiceImpl;

public class EditProduitServlet extends HttpServlet {
    private static final ProduitService service = ProduitServiceImpl.getInstance();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        Long id = Long.parseLong(req.getParameter("id"));
        Produit p = service.getProduitById(id);

        req.setAttribute("produitEdit", p);
        req.setAttribute("listeProduits", service.getAllProduits());
        req.getRequestDispatcher("index.jsp").forward(req, resp);
    }
}