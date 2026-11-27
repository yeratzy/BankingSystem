# Banking System Simulator — UML Class Diagram

The diagram below reflects the Java project structure and class relationships.

```mermaid
classDiagram
direction TB

class Account {
  <<abstract>>
  -String id
  -String owner
  #double balance
  +getId() String
  +getOwner() String
  +getBalance() double
  +deposit(amount) void
  +withdraw(amount)* void
  +getType()* String
  +toFileLine() String
}

class DepositAccount {
  <<abstract>>
  +withdraw(amount) void
}

class SavingsAccount {
  -InterestStrategy interestStrategy
  +applyInterest() void
  +getType() String
}

class CheckingAccount {
  +getType() String
}

class CreditAccount {
  -double creditLimit
  +getCreditLimit() double
  +withdraw(amount) void
  +getType() String
}

class Transaction {
  -String id
  -String type
  -String fromAccount
  -String toAccount
  -double amount
  -LocalDateTime dateTime
  +toFileLine() String
  +fromFileLine(line)$ Transaction
}

class AccountFactory {
  +fromFileLine(line)$ Account
}

class Transferable {
  <<interface>>
  +transfer(fromId, toId, amount) void
}

class InterestBearing {
  <<interface>>
  +applyInterest() void
}

class InterestStrategy {
  <<interface>>
  +calculate(balance) double
}

class SimpleInterestStrategy {
  -double rate
  +calculate(balance) double
}

class BankService {
  -List~Account~ accounts
  -Set~String~ accountIds
  -Map~String, Account~ accountMap
  -List~Transaction~ transactions
  -Repository~Account~ accountRepository
  -Repository~Transaction~ transactionRepository
  +loadData() void
  +saveData() void
  +addAccount(account) void
  +findAccount(id) Account
  +deposit(id, amount) void
  +withdraw(id, amount) void
  +transfer(fromId, toId, amount) void
  +applyInterest(id) void
  +searchByOwner(keyword) List~Account~
  +getAccountsSortedByBalance() List~Account~
  +getTotalBalance() double
}

class Repository~T~ {
  <<interface>>
  +findAll() List~T~
  +saveAll(items) void
}

class FileRepository~T~ {
  -Path path
  -Function~T, String~ serializer
  -Function~String, T~ parser
  +findAll() List~T~
  +saveAll(items) void
}

class AccountNotFoundException {
  +AccountNotFoundException(message)
}

class InsufficientFundsException {
  +InsufficientFundsException(message)
}

class Main {
  +main(args)$ void
}

Account <|-- DepositAccount
DepositAccount <|-- SavingsAccount
DepositAccount <|-- CheckingAccount
Account <|-- CreditAccount

InterestBearing <|.. SavingsAccount
InterestStrategy <|.. SimpleInterestStrategy
Transferable <|.. BankService
Repository~T~ <|.. FileRepository~T~

SavingsAccount --> InterestStrategy : uses
BankService --> Account : manages
BankService --> Transaction : records
BankService --> Repository~Account~ : persists accounts
BankService --> Repository~Transaction~ : persists transactions
AccountFactory ..> Account : creates from file
Main ..> BankService : uses
Main ..> AccountFactory : loads accounts
Main ..> FileRepository : creates repositories

AccountNotFoundException --|> Exception
InsufficientFundsException --|> Exception
```

## Package structure

- `model`: `Account`, `DepositAccount`, `SavingsAccount`, `CheckingAccount`, `CreditAccount`, `Transaction`, `AccountFactory`
- `service`: `BankService`, `Transferable`, `InterestBearing`, `InterestStrategy`, `SimpleInterestStrategy`
- `repository`: `Repository<T>`, `FileRepository<T>`
- `exceptions`: `AccountNotFoundException`, `InsufficientFundsException`
- `app`: `Main`

## Notes for the presentation

- `Account` is the abstract parent class. `DepositAccount` extends it, and `SavingsAccount` and `CheckingAccount` extend `DepositAccount`. `CreditAccount` extends `Account`.
- `SavingsAccount` implements `InterestBearing` and uses the `InterestStrategy` interface.
- `BankService` implements `Transferable` and coordinates account operations.
- `Repository<T>` is a generic interface; `FileRepository<T>` implements it for file storage.
- The two custom exceptions extend Java's `Exception` class.
