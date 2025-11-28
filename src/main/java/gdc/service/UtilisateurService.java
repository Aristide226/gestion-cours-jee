package gdc.service;

import gdc.model.Utilisateur;

public interface UtilisateurService {
	
    public void enregistrerUtilisateur(Utilisateur utilisateur);
    public Utilisateur authentifier(String email, String motDePasse);
    public Utilisateur trouverParEmail(String email);
}
