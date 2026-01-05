package ma.projet.tp15graphql.entities;

/*
 * ===========================================================================
 * Account Type Enumeration
 * ===========================================================================
 * @author      CHAKRA Hossam
 * @version     1.0
 * @since       2024
 * @description Defines the supported types of bank accounts in the system.
 * ===========================================================================
 */

/**
 * Enumeration representing available account types.
 * COURANT: Current/Checking account
 * EPARGNE: Savings account
 *
 * @author CHAKRA Hossam
 */
public enum TypeCompte {
    /** Current/Checking account type */
    COURANT,
    /** Savings account type */
    EPARGNE
}