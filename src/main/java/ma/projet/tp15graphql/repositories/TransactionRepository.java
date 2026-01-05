package ma.projet.tp15graphql.repositories;

/*
 * ===========================================================================
 * Transaction Repository - Data Access Layer
 * ===========================================================================
 * @author      CHAKRA Hossam
 * @version     1.0
 * @since       2024
 * @description Spring Data JPA repository for transaction persistence.
 *              Provides custom queries for filtering and aggregation.
 * ===========================================================================
 */

import ma.projet.tp15graphql.entities.Compte;
import ma.projet.tp15graphql.entities.Transaction;
import ma.projet.tp15graphql.entities.TypeTransaction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repository interface for Transaction entity database operations.
 * Provides finder methods and custom aggregate queries.
 *
 * @author CHAKRA Hossam
 */
@Repository
public interface TransactionRepository extends JpaRepository<Transaction, Long> {

    /**
     * Finds all transactions belonging to a specific account.
     *
     * @param compte The account entity to filter by
     * @return List of transactions for the given account
     */
    List<Transaction> findByCompte(Compte compte);

    /**
     * Calculates the sum of all transaction amounts filtered by type.
     *
     * @param type Transaction type (DEPOT or RETRAIT)
     * @return Sum of amounts for the specified transaction type
     */
    @Query("SELECT SUM(t.montant) FROM Transaction t WHERE t.type = :type")
    double sumByType(@Param("type") TypeTransaction type);
}
