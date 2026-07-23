# Bank System — Pure Domain Core

A banking domain core for money transfers between accounts, built with **Clean Architecture (Ports & Adapters)** principles. Written in **pure Java 21** with zero coupling to frameworks, databases, or web layers.

## 📋 Technical Glossary

| Term | Description |
|------|-------------|
| **Account** | A bank account with an owner and a balance |
| **TransferService** | Core service that handles transfers between accounts |
| **InsufficientFundsException** | Thrown when a transfer exceeds the source account balance |
| **AccountRepository** | Port (interface) for account persistence |

## 🏗️ Architecture — Clean Architecture / Ports & Adapters

```
src/main/java/com/bank/domain/
├── model/                         # Pure domain entities
│   └── Account.java               #   Balance management with validation
├── exception/                     # Custom business exceptions
│   └── InsufficientFundsException.java
├── repository/                    # Ports — persistence interfaces
│   └── AccountRepository.java
└── service/                       # Business logic
    └── TransferService.java       #   Constructor-based injection
```

## ✅ Requirements Met

- ✅ **Pure domain core**: No frameworks, no databases, no web annotations
- ✅ **English only**: All naming in English
- ✅ **Constructor injection**: `TransferService` receives `AccountRepository` via constructor
- ✅ **AAA pattern**: All tests structured with Arrange, Act, Assert
- ✅ **assertThrows**: Business exceptions tested
- ✅ **Mockito isolation**: `@Mock` and `@InjectMocks` for test doubles
- ✅ **100% coverage**: JaCoCo with Branch and Line enforcement

## 🚀 How to Run

### Run the test suite
```bash
mvn clean test
```

### Generate coverage report
```bash
mvn jacoco:report
```

### View coverage evidence
Open in your browser:
```
target/site/jacoco/index.html
```
