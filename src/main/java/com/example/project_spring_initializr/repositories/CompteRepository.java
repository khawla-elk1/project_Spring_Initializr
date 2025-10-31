package com.example.project_spring_initializr.repositories;
import com.example.project_spring_initializr.entities.Compte;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository // Facultatif car elle étend JpaRepository, mais bonne pratique
public interface CompteRepository extends JpaRepository<Compte, Long> {
    // JpaRepository fournit automatiquement les méthodes CRUD (save, findAll, findById, delete, etc.)

    // On pourrait ajouter des méthodes personnalisées ici, par exemple :
    // List<Compte> findByTypeCompte(TypeCompte type);
}