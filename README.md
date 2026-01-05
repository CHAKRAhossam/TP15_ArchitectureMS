# TP15 - GraphQL Banking API with Spring Boot

## 📋 Description

This project implements a **GraphQL-based Banking API** using Spring Boot and Spring for GraphQL. The application provides a complete CRUD interface for managing bank accounts (Comptes) and transactions, leveraging the power of GraphQL for flexible and efficient data querying.

### Key Features
- 🏦 Bank account management (CRUD operations)
- 💰 Transaction processing (deposits and withdrawals)
- 📊 Real-time statistics and aggregations
- 🔍 Flexible GraphQL queries and mutations
- 📦 H2 in-memory database for development

## 🛠️ Technologies

| Technology | Version | Purpose |
|------------|---------|---------|
| Java | 17+ | Programming Language |
| Spring Boot | 3.x | Application Framework |
| Spring for GraphQL | Latest | GraphQL Integration |
| Spring Data JPA | Latest | Data Persistence |
| H2 Database | Latest | In-Memory Database |
| Lombok | Latest | Boilerplate Reduction |
| Maven | 3.x | Build Tool |

## 📁 Project Structure

```
TP15-Microservices/
├── src/
│   ├── main/
│   │   ├── java/ma/projet/tp15graphql/
│   │   │   ├── controllers/
│   │   │   │   ├── CompteControllerGraphQL.java    # Account GraphQL endpoints
│   │   │   │   └── TransactionControllerGraphQL.java # Transaction GraphQL endpoints
│   │   │   ├── entities/
│   │   │   │   ├── Compte.java                     # Account entity
│   │   │   │   ├── Transaction.java                # Transaction entity
│   │   │   │   ├── TypeCompte.java                 # Account type enum
│   │   │   │   └── TypeTransaction.java            # Transaction type enum
│   │   │   ├── repositories/
│   │   │   │   ├── CompteRepository.java           # Account data access
│   │   │   │   └── TransactionRepository.java      # Transaction data access
│   │   │   ├── dto/
│   │   │   │   └── TransactionRequest.java         # Transaction input DTO
│   │   │   └── Tp15GraphQlApplication.java         # Main application
│   │   └── resources/
│   │       ├── graphql/
│   │       │   └── schema.graphqls                 # GraphQL schema definition
│   │       └── application.properties              # App configuration
│   └── test/
├── pom.xml
└── README.md
```

## 🚀 Getting Started

### Prerequisites
- JDK 17 or higher
- Maven 3.6+

### Running the Application

```bash
# Clone the repository
git clone https://github.com/CHAKRAhossam/TP15_ArchitectureMS.git

# Navigate to project directory
cd TP15_ArchitectureMS

# Build and run
mvn spring-boot:run
```

### Accessing GraphQL Playground
Open your browser and navigate to: `http://localhost:8080/graphiql`

## 📝 GraphQL Operations

### Example Queries

```graphql
# Get all accounts
query {
  allComptes {
    id
    solde
    dateCreation
    type
  }
}

# Get account by ID
query {
  compteById(id: 1) {
    id
    solde
    type
  }
}

# Get transaction statistics
query {
  transactionStats {
    count
    sumDepots
    sumRetraits
  }
}
```

### Example Mutations

```graphql
# Create new account
mutation {
  saveCompte(compte: {solde: 5000.0, type: COURANT}) {
    id
    solde
    dateCreation
  }
}

# Add transaction
mutation {
  addTransaction(transactionRequest: {
    compteId: 1
    montant: 1000.0
    date: "2024-01-15"
    type: DEPOT
  }) {
    id
    montant
    type
  }
}
```

## 👤 Author

**CHAKRA Hossam**

## 📸 Screenshots

### GraphQL Playground Interface
<img width="1280" height="768" alt="GraphQL Query Example" src="https://github.com/user-attachments/assets/198053ef-e9b2-46a4-81a6-980d0fa71043" />

### Account Query Results
<img width="1280" height="764" alt="Account Query" src="https://github.com/user-attachments/assets/d58d7fba-a5ec-4979-8d16-9ec2aa5d4531" />

### Transaction Operations
<img width="1279" height="764" alt="Transaction Mutation" src="https://github.com/user-attachments/assets/3cedd1c5-d371-4ab6-8dd6-6daf74c438a1" />


