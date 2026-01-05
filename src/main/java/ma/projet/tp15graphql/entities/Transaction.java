package ma.projet.tp15graphql.entities;

/*
 * ===========================================================================
 * Transaction Entity - Banking Domain Model
 * ===========================================================================
 * @author      CHAKRA Hossam
 * @version     1.0
 * @since       2024
 * @description JPA Entity representing a banking transaction. Supports both
 *              deposit (DEPOT) and withdrawal (RETRAIT) operations.
 *              Maintains a many-to-one relationship with account entity.
 * ===========================================================================
 */

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

/**
 * Transaction entity for persisting banking operations.
 * Each transaction is linked to exactly one account (Compte).
 *
 * @author CHAKRA Hossam
 */
@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Transaction {

    /** Primary key - auto-generated */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /** Transaction amount in currency units */
    private double montant;

    /** Date when the transaction was executed */
    private Date date;

    /** Transaction type: DEPOT (deposit) or RETRAIT (withdrawal) */
    @Enumerated(EnumType.STRING)
    private TypeTransaction type;

    /** Associated bank account */
    @ManyToOne
    private Compte compte;
}
