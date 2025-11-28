package gdc.service;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.inject.Produces;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

@ApplicationScoped
public class DaoProducer {

 // Injecte l'EntityManager directement via le conteneur de persistance (persistence.xml)
 @PersistenceContext(unitName = "gestionCoursPU")
 private EntityManager entityManager;

 // Cette méthode rend l'EntityManager disponible pour l'injection via @Inject
 @Produces
 public EntityManager getEntityManager() {
     return entityManager;
 }
}