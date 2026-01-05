package ma.projet.tp15graphql.repositories;

/*
 * ===========================================================================
 * Account Repository - Data Access Layer
 * ===========================================================================
 * @author      CHAKRA Hossam
 * @version     1.0
 * @since       2024
 * @description Spring Data JPA repository providing database operations for
 *              bank account entities. Includes custom aggregate queries.
 * ===========================================================================
 */

import ma.projet.tp15graphql.entities.Compte;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

/**
 * Repository interface for Compte (Account) entity operations.
 * Extends JpaRepository to provide CRUD and pagination capabilities.
 *
 * @author CHAKRA Hossam
 */
public interface CompteRepository extends JpaRepository<Compte, Long> {

    /**
     * Calculates the total sum of all account balances.
     *
     * @return The aggregate sum of solde field across all accounts
     */
    @Query("SELECT SUM(c.solde) FROM Compte c")
    Double sumSoldes();
}