package ma.projet.tp15graphql.entities;

/*
 * ===========================================================================
 * Transaction Type Enumeration
 * ===========================================================================
 * @author      CHAKRA Hossam
 * @version     1.0
 * @since       2024
 * @description Defines the supported types of banking transactions.
 * ===========================================================================
 */

/**
 * Enumeration representing available transaction types.
 *
 * @author CHAKRA Hossam
 */
public enum TypeTransaction {
    /** Deposit transaction - adds funds to account */
    DEPOT,
    /** Withdrawal transaction - removes funds from account */
    RETRAIT
}
