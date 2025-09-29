# ATM System - Low Level Design Implementation

This project implements a comprehensive ATM (Automated Teller Machine) system following object-oriented design principles and low-level design patterns.

## System Overview

The ATM system consists of several key components that work together to provide banking services:

### Core Components

1. **ATM Main Controller**: Coordinates all operations and manages the user session
2. **Card Reader**: Handles card insertion, reading, and ejection
3. **PIN Interface**: Manages PIN entry and validation
4. **Cash Dispenser**: Handles cash withdrawal with note optimization
5. **Printer**: Prints transaction receipts and statements
6. **Deposit Slot**: Manages cash/check deposits and validation
7. **Bank Interface**: Communicates with bank systems for validation and transactions

### Class Diagram (Mermaid UML)

```mermaid
classDiagram
   class ATM {
      -CardReader cardReader
      -PinInterface pinInterface
      -CashDispenser cashDispenser
      -Printer printer
      -DepositSlot depositSlot
      -Bank bank
      +authenticateCard(card : com.atm.model.Card) : boolean
      +processTransaction(t : com.atm.transaction.Transaction)
      +ejectCard()
      +startATMSession()
   }

   class CardReader {
      -boolean cardInserted
      -com.atm.model.Card currentCard
      +insertCard()
      +readCardData() : com.atm.model.Card
      +ejectCard()
   }

   class PinInterface {
      -java.util.Scanner scanner
      +enterPin() : String
      +validatePin(pin : String, card : com.atm.model.Card) : boolean
      +enterNewPin() : String
   }

   class CashDispenser {
      -Map~Note,Integer~ noteInventory
      +dispenseCash(amount : double)
      +optimizeNotes(amount : double) : Map~Note,Integer~
   }

   class Printer {
      -boolean paperAvailable
      -boolean inkAvailable
      +printReceipt(transactionDetails : String)
      +printMiniStatement(accountNumber : String, balance : double, transactionId : String)
      +printTransactionReceipt(transactionType : String, amount : double, balance : double, accountNumber : String, transactionId : String)
   }

   class DepositSlot {
      -boolean depositInProgress
      -double pendingAmount
      +acceptDeposit(amount : double)
      +validateDeposit() : boolean
      +returnDeposit()
   }

   class Card {
      -cardNumber : String
      -expiryDate : java.util.Date
      -account : com.atm.model.Account
      -bank : com.atm.model.Bank
      +isExpired() : boolean
   }

   class Account {
      -accountNumber : String
      -balance : double
      +debit(amount : double)
      +credit(amount : double)
      +getBalance() : double
      +getAccountNumber() : String
   }

   class Bank {
      <<interface>>
      +validateCard(card : com.atm.model.Card) : boolean
      +executeTransaction(t : com.atm.transaction.Transaction) : boolean
   }

   class BankA {
      +validateCard(card : com.atm.model.Card) : boolean
      +executeTransaction(t : com.atm.transaction.Transaction) : boolean
   }

   class Transaction {
      <<abstract>>
      -transactionId : String
      -date : java.util.Date
      -account : com.atm.model.Account
      +execute(account : com.atm.model.Account)
      +getTransactionId() : String
      +getDate() : java.util.Date
      +getAccount() : com.atm.model.Account
   }

   class Withdrawal {
      -amount : double
      +execute(account : com.atm.model.Account)
      +getAmount() : double
   }

   class Deposit {
      -amount : double
      +execute(account : com.atm.model.Account)
      +getAmount() : double
   }

   class MiniStatement {
      +execute(account : com.atm.model.Account)
   }

   class ChangePin {
      -oldPin : String
      -newPin : String
      -card : com.atm.model.Card
      +execute(account : com.atm.model.Account)
   }

   ATM --> CardReader
   ATM --> PinInterface
   ATM --> CashDispenser
   ATM --> Printer
   ATM --> DepositSlot
   ATM --> Bank
   CardReader --> Card
   Card --> Account
   Card --> Bank
   Bank <|.. BankA
   Transaction <|-- Withdrawal
   Transaction <|-- Deposit
   Transaction <|-- MiniStatement
   Transaction <|-- ChangePin
```

## Features

### Supported Transactions
- **Withdrawal**: Cash withdrawal with intelligent note dispensing
- **Deposit**: Cash and check deposits with validation
- **Mini Statement**: Account balance and recent transaction information
- **PIN Change**: Secure PIN modification

### Hardware Simulation
- Card reader with insertion/ejection
- PIN pad with secure input
- Cash dispenser with multiple denominations ($5, $10, $20, $50, $100)
- Receipt printer for transaction records
- Deposit slot with validation capabilities

### Security Features
- Card validation through bank interface
- PIN verification
- Transaction authentication
- Secure session management

## Technical Implementation

### Design Patterns Used
- **Strategy Pattern**: Different transaction types implement common interface
- **Template Method**: Transaction processing follows defined steps
- **Facade Pattern**: ATM class provides simplified interface to complex subsystems
- **Factory Pattern**: Bank interface allows multiple bank implementations

### Key Features
- **Note Optimization**: Cash dispenser optimizes note combinations for withdrawals
- **Error Handling**: Comprehensive exception handling throughout the system
- **Transaction Logging**: All transactions are logged with unique IDs
- **Receipt Generation**: Formatted receipts for all transactions
- **Session Management**: Complete session lifecycle from card insertion to ejection

## How to Run

### Prerequisites
- Java 11 or higher
- Maven 3.6 or higher

### Compilation and Execution

1. **Compile the project**:
   ```bash
   mvn compile
   ```

2. **Run tests**:
   ```bash
   mvn test
   ```

3. **Run the application**:
   ```bash
   mvn exec:java
   ```

4. **Create executable JAR**:
   ```bash
   mvn package
   java -jar target/atm-system-1.0.0.jar
   ```

## Usage Instructions

1. **Start the application** - The ATM will initialize and welcome you
2. **Card Authentication** - A sample card is provided for demonstration
3. **PIN Entry** - Enter any 4-digit PIN (e.g., "1234")
4. **Select Transaction**:
   - Choose from withdrawal, deposit, mini statement, or PIN change
   - Follow on-screen prompts for each transaction type
5. **Receipt Printing** - Receipts are automatically printed for all transactions
6. **Session End** - Choose exit or complete transactions to end session

## Sample Data

The system comes with pre-configured sample data:
- **Account Number**: 123456789
- **Initial Balance**: $1000.00
- **Card Number**: 1234567890123456
- **Accepted PIN**: Any 4-digit number

## Cash Dispenser Configuration

The cash dispenser is initialized with:
- $100 notes: 100 pieces
- $50 notes: 100 pieces  
- $20 notes: 200 pieces
- $10 notes: 300 pieces
- $5 notes: 400 pieces

## Testing

The project includes comprehensive unit tests covering:
- Account operations (debit/credit)
- Transaction processing
- Error scenarios and edge cases
- Hardware component functionality

Run tests with: `mvn test`

## Extension Points

The system is designed for extensibility:
- **New Transaction Types**: Extend the Transaction abstract class
- **Additional Banks**: Implement the Bank interface
- **Enhanced Hardware**: Add new hardware components
- **Security Features**: Integrate with external authentication systems

## Error Handling

The system handles various error scenarios:
- Invalid card or expired cards
- Insufficient balance for withdrawals
- Hardware failures (printer, dispenser)
- Invalid transaction amounts
- Network communication errors

## Future Enhancements

Potential improvements could include:
- Database integration for persistent storage
- Network communication with real bank systems
- Enhanced security with encryption
- Multi-language support
- Accessibility features
- Mobile app integration
- Real-time fraud detection

## Architecture Benefits

- **Modularity**: Clear separation of concerns
- **Testability**: Each component can be tested independently
- **Maintainability**: Easy to modify and extend individual components
- **Scalability**: Can support multiple ATM instances and bank integrations
- **Reliability**: Comprehensive error handling and recovery mechanisms