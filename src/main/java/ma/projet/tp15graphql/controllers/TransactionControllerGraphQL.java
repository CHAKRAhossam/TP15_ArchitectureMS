package ma.projet.tp15graphql.controllers;

/*
 * ===========================================================================
 * Transaction GraphQL Controller - Banking Microservice
 * ===========================================================================
 * @author      CHAKRA Hossam
 * @version     1.0
 * @since       2024
 * @description Controller class managing GraphQL operations for banking
 *              transactions. Provides query and mutation endpoints for
 *              transaction management including deposits, withdrawals,
 *              and statistical analysis.
 * ===========================================================================
 */

import lombok.AllArgsConstructor;
import ma.projet.tp15graphql.dto.TransactionRequest;
import ma.projet.tp15graphql.entities.Compte;
import ma.projet.tp15graphql.entities.Transaction;
import ma.projet.tp15graphql.entities.TypeTransaction;
import ma.projet.tp15graphql.repositories.CompteRepository;
import ma.projet.tp15graphql.repositories.TransactionRepository;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import java.util.List;
import java.util.Map;

/**
 * GraphQL Controller for handling banking transaction operations.
 * Exposes mutations for creating transactions and queries for retrieving
 * transaction data and computing aggregated statistics.
 *
 * @author CHAKRA Hossam
 */
@Controller
@AllArgsConstructor
public class TransactionControllerGraphQL {

    private CompteRepository compteRepository;
    private TransactionRepository transactionRepository;

    /**
     * Creates a new banking transaction (deposit or withdrawal).
     * Associates the transaction with an existing account.
     *
     * @param transactionRequest DTO containing transaction details
     * @return The persisted Transaction entity
     * @throws RuntimeException if the account is not found
     */
    @MutationMapping
    public Transaction addTransaction(@Argument TransactionRequest transactionRequest) {
        Compte compte = compteRepository.findById(transactionRequest.getCompteId())
                .orElseThrow(() -> new RuntimeException("Compte not found"));

        Transaction transaction = new Transaction();
        transaction.setMontant(transactionRequest.getMontant());
        transaction.setDate(transactionRequest.getDate());
        transaction.setType(transactionRequest.getType());
        transaction.setCompte(compte);

        return transactionRepository.save(transaction);
    }

    /**
     * Retrieves all transactions associated with a specific account.
     * Useful for displaying transaction history in client applications.
     *
     * @param id The unique identifier of the account
     * @return List of Transaction entities linked to the account
     * @throws RuntimeException if the account does not exist
     */
    @QueryMapping
    public List<Transaction> compteTransactions(@Argument Long id) {
        Compte compte = compteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Compte not found"));

        return transactionRepository.findByCompte(compte);
    }

    /**
     * Computes global transaction statistics across all accounts.
     * Returns aggregated data including total count, sum of deposits,
     * and sum of withdrawals.
     *
     * @return Map containing 'count', 'sumDepots', 'sumRetraits' keys
     */
    @QueryMapping
    public Map<String, Object> transactionStats() {
        long count = transactionRepository.count();
        double sumDepots = transactionRepository.sumByType(TypeTransaction.DEPOT);
        double sumRetraits = transactionRepository.sumByType(TypeTransaction.RETRAIT);

        return Map.of(
                "count", count,
                "sumDepots", sumDepots,
                "sumRetraits", sumRetraits
        );
    }
}
