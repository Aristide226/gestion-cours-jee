package gdc.service;

import gdc.model.Utilisateur;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.persistence.NoResultException;

@ApplicationScoped // Gardons ApplicationScoped pour que l'usine ne soit créée qu'une fois
public class UtilisateurServiceImpl implements UtilisateurService { 

    // L'usine de persistance est créée une seule fois au démarrage
    private final EntityManagerFactory emf;

    public UtilisateurServiceImpl() {
        // Crée l'usine à partir de votre unité de persistance définie dans persistence.xml
        this.emf = Persistence.createEntityManagerFactory("gestionCoursPU"); 
    }

    // --- Gestion des Transactions Manuelle (obligatoire en Resource-Local) ---

    @Override
    public void enregistrerUtilisateur(Utilisateur user) {
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();
        try {
            em.persist(user); 
            em.getTransaction().commit();
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            throw new RuntimeException("Erreur lors de l'enregistrement de l'utilisateur", e);
        } finally {
            em.close();
        }
    }

    @Override
    public Utilisateur trouverParEmail(String email) {
        EntityManager em = emf.createEntityManager();
        try {
            return em.createQuery("SELECT u FROM Utilisateur u WHERE u.email = :email", Utilisateur.class)
                     .setParameter("email", email)
                     .getSingleResult();
        } catch (NoResultException e) {
            return null;
        } finally {
            em.close();
        }
    }

    // La méthode authentifier() n'a pas besoin d'être modifiée.
    @Override
    public Utilisateur authentifier(String email, String motDePasse) {
        Utilisateur user = trouverParEmail(email);
        if (user != null && user.getMotDePasse().equals(motDePasse)) {
            return user;
        }
        return null;
    }
}