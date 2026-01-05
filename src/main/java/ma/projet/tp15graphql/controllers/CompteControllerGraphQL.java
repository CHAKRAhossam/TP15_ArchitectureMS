package ma.projet.tp15graphql.controllers;

import lombok.AllArgsConstructor;
import ma.projet.tp15graphql.entities.Compte;
import ma.projet.tp15graphql.repositories.CompteRepository;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import java.util.List;
import java.util.Map;

/**
 * Contrôleur GraphQL pour la gestion des comptes bancaires
 * @author CHAKRA Hossam - TP15 Architecture Microservices
 */
@Controller
@AllArgsConstructor
public class CompteControllerGraphQL {
    private CompteRepository compteRepository;

    /** Récupère l'ensemble des comptes */
    @QueryMapping
    public List<Compte> allComptes(){
        return compteRepository.findAll();
    }

    /** Recherche un compte par son identifiant */
    @QueryMapping
    public Compte compteById(@Argument Long id){
        Compte compte = compteRepository.findById(id).orElse(null);
        if(compte == null) throw new RuntimeException(String.format("Compte %s not found", id));
        else return compte;
    }

    /** Enregistre ou met à jour un compte */
    @MutationMapping
    public Compte saveCompte(@Argument Compte compte){
        return compteRepository.save(compte);
    }

    /** Calcule les statistiques globales des soldes */
    @QueryMapping
    public Map<String, Object> totalSolde() {
        long count = compteRepository.count();
        double sum = compteRepository.sumSoldes();
        double average = count > 0 ? sum / count : 0;

        return Map.of(
                "count", count,
                "sum", sum,
                "average", average
        );
    }
}
