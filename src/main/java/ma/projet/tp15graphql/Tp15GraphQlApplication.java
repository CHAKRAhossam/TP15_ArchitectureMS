package ma.projet.tp15graphql;

/*
 * ===========================================================================
 * GraphQL Banking API - Spring Boot Application
 * ===========================================================================
 * @author      CHAKRA Hossam
 * @version     1.0
 * @since       2024
 * @description Main entry point for the GraphQL Banking microservice.
 *              This application exposes a GraphQL API for managing bank
 *              accounts and transactions using Spring for GraphQL.
 * ===========================================================================
 */

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Main Spring Boot application class.
 * Bootstraps the GraphQL banking microservice.
 *
 * @author CHAKRA Hossam
 */
@SpringBootApplication
public class Tp15GraphQlApplication {

    /**
     * Application entry point.
     *
     * @param args Command line arguments
     */
    public static void main(String[] args) {
        SpringApplication.run(Tp15GraphQlApplication.class, args);
    }
}
