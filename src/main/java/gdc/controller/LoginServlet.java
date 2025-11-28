package gdc.controller;

import java.io.IOException;


import gdc.model.Role;
import gdc.model.Utilisateur;
import gdc.service.UtilisateurService;
import jakarta.inject.Inject;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

/**
 * Servlet implementation class LoginServlet
 */
@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public LoginServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	
	// CDI Injecte le contrat de service (IUtilisateurService)
    @Inject
    private UtilisateurService utilisateurService;

    // Le formulaire de la JSP est envoyé en POST
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        // 1. Récupération des données du formulaire
        String email = request.getParameter("email");
        String motDePasse = request.getParameter("motDePasse");

        // 2. Appel de la logique métier
        Utilisateur utilisateurConnecte = utilisateurService.authentifier(email, motDePasse);

        if (utilisateurConnecte != null) {
            // AUTHENTIFICATION RÉUSSIE
            
            // 3. Stockage de l'utilisateur dans la Session HTTP (Gère l'état de connexion)
            HttpSession session = request.getSession(true);
            session.setAttribute("utilisateur", utilisateurConnecte);

            // 4. Redirection selon le rôle
            String redirectionURL;
            if (utilisateurConnecte.getRole() == Role.PROFESSEUR) {
                redirectionURL = "espaceProfesseur.jsp"; 
            } else {
                redirectionURL = "catalogueCours.jsp"; 
            }

            // Utilise sendRedirect pour empêcher le "re-submit" si l'utilisateur rafraîchit
            response.sendRedirect(request.getContextPath() + "/" + redirectionURL);

        } else {
            // ÉCHEC DE L'AUTHENTIFICATION
            
            // 3. Stockage d'un message d'erreur dans l'objet Request
            request.setAttribute("erreurMessage", "Identifiants invalides. Veuillez réessayer.");

            // 4. Retour à la page de connexion (via forward pour conserver les attributs de la Request)
            request.getRequestDispatcher("/login.jsp").forward(request, response);
        }
    }

}
