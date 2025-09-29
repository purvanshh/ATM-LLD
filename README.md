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

### Class Structure

```
com.atm/
├── ATM.java                    # Main ATM controller
├── ATMMain.java               # Application entry point
├── model/
│   ├── Account.java           # Bank account representation
│   ├── Card.java              # ATM card representation
│   ├── Bank.java              # Bank interface
│   └── BankA.java             # Concrete bank implementation
├── hardware/
│   ├── CardReader.java        # Card reading functionality
│   ├── PinInterface.java      # PIN entry and validation
│   ├── CashDispenser.java     # Cash dispensing with note optimization
│   ├── Printer.java           # Receipt printing
│   └── DepositSlot.java       # Deposit handling
└── transaction/
    ├── Transaction.java        # Abstract transaction base class
    ├── Withdrawal.java        # Withdrawal transaction
    ├── Deposit.java           # Deposit transaction
    ├── MiniStatement.java     # Mini statement transaction
    └── ChangePin.java         # PIN change transaction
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