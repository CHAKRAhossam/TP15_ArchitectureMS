package ma.projet.tp15graphql.dto;

/*
 * ===========================================================================
 * Transaction Request DTO
 * ===========================================================================
 * @author      CHAKRA Hossam
 * @version     1.0
 * @since       2024
 * @description Data Transfer Object for creating new transactions via
 *              GraphQL mutations. Encapsulates input parameters.
 * ===========================================================================
 */

import lombok.Data;
import ma.projet.tp15graphql.entities.TypeTransaction;

import java.util.Date;

/**
 * DTO class for transaction creation requests.
 * Used to transfer data from GraphQL mutation input.
 *
 * @author CHAKRA Hossam
 */
@Data
public class TransactionRequest {
    /** ID of the target account */
    private Long compteId;
    /** Transaction amount */
    private double montant;
    /** Transaction execution date */
    private Date date;
    /** Type of transaction (DEPOT/RETRAIT) */
    private TypeTransaction type;
}
