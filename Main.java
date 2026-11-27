package app;

import exceptions.AccountNotFoundException;
import exceptions.InsufficientFundsException;
import model.*;
import repository.FileRepository;
import repository.Repository;
import service.BankService;

import java.util.List;
import java.util.Scanner;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        Repository<Account> accountRepo = new FileRepository<>(
                "data/accounts.txt", Account::toFileLine, AccountFactory::fromFileLine);
        Repository<Transaction> transactionRepo = new FileRepository<>(
                "data/transactions.txt", Transaction::toFileLine, Transaction::fromFileLine);

        BankService bank = new BankService(accountRepo, transactionRepo);
        bank.loadData();

        System.out.println("================================");
        System.out.println("      BANKING SYSTEM");
        System.out.println("================================");

        boolean running = true;
        while (running) {
            printMenu();
            int choice = readInt("Choose an option: ");

            try {
                switch (choice) {
                    case 1: createAccount(bank); break;
                    case 2: showAccounts(bank.getAccounts()); break;
                    case 3: deposit(bank); break;
                    case 4: withdraw(bank); break;
                    case 5: transfer(bank); break;
                    case 6: showTransactions(bank.getTransactions()); break;
                    case 7: applyInterest(bank); break;
                    case 8: searchAccounts(bank); break;
                    case 9:
                        System.out.printf("Total balance in all accounts: %.2f%n", bank.getTotalBalance());
                        break;
                    case 0:
                        bank.saveData();
                        running = false;
                        System.out.println("Data saved. Goodbye!");
                        break;
                    default: System.out.println("Invalid menu option.");
                }
            } catch (AccountNotFoundException | InsufficientFundsException | IllegalArgumentException ex) {
                System.out.println("Error: " + ex.getMessage());
            } catch (Exception ex) {
                System.out.println("Unexpected error: " + ex.getMessage());
            }
            System.out.println();
        }
        scanner.close();
    }

    private static void printMenu() {
        System.out.println("1. Create account");
        System.out.println("2. View all accounts");
        System.out.println("3. Deposit money");
        System.out.println("4. Withdraw money");
        System.out.println("5. Transfer money");
        System.out.println("6. View transactions");
        System.out.println("7. Apply interest");
        System.out.println("8. Search account by owner");
        System.out.println("9. Show total bank balance");
        System.out.println("0. Save and exit");
    }

    private static void createAccount(BankService bank) {
        System.out.println("Account type: 1-Savings, 2-Checking, 3-Credit");
        int type = readInt("Choose type: ");
        String id = readText("Account ID: ");
        String owner = readText("Owner name: ");
        double balance = readDouble("Initial balance: ");

        Account account;
        switch (type) {
            case 1: account = new SavingsAccount(id, owner, balance); break;
            case 2: account = new CheckingAccount(id, owner, balance); break;
            case 3:
                double limit = readDouble("Credit limit: ");
                account = new CreditAccount(id, owner, balance, limit);
                break;
            default: throw new IllegalArgumentException("Unknown account type.");
        }
        bank.addAccount(account);
        System.out.println("Account created successfully.");
    }

    private static void showAccounts(List<Account> accounts) {
        if (accounts.isEmpty()) {
            System.out.println("No accounts found.");
            return;
        }
        for (Account account : accounts) System.out.println(account);
    }

    private static void deposit(BankService bank) throws AccountNotFoundException {
        String id = readText("Account ID: ");
        double amount = readDouble("Amount to deposit: ");
        bank.deposit(id, amount);
        System.out.println("Deposit completed.");
    }

    private static void withdraw(BankService bank)
            throws AccountNotFoundException, InsufficientFundsException {
        String id = readText("Account ID: ");
        double amount = readDouble("Amount to withdraw: ");
        bank.withdraw(id, amount);
        System.out.println("Withdrawal completed.");
    }

    private static void transfer(BankService bank)
            throws AccountNotFoundException, InsufficientFundsException {
        String from = readText("From account ID: ");
        String to = readText("To account ID: ");
        double amount = readDouble("Amount to transfer: ");
        bank.transfer(from, to, amount);
        System.out.println("Transfer completed.");
    }

    private static void showTransactions(List<Transaction> transactions) {
        if (transactions.isEmpty()) {
            System.out.println("No transactions yet.");
            return;
        }
        for (Transaction transaction : transactions) System.out.println(transaction);
    }

    private static void applyInterest(BankService bank) throws AccountNotFoundException {
        String id = readText("Savings account ID: ");
        bank.applyInterest(id);
        System.out.println("Interest applied.");
    }

    private static void searchAccounts(BankService bank) {
        String name = readText("Enter owner name or part of name: ");
        List<Account> found = bank.searchByOwner(name);
        showAccounts(found);
    }

    private static String readText(String prompt) {
        System.out.print(prompt);
        String value = scanner.nextLine().trim();
        if (value.isEmpty()) throw new IllegalArgumentException("Input cannot be empty.");
        return value;
    }

    private static int readInt(String prompt) {
        System.out.print(prompt);
        try {
            return Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException ex) {
            throw new IllegalArgumentException("Please enter a whole number.");
        }
    }

    private static double readDouble(String prompt) {
        System.out.print(prompt);
        try {
            double value = Double.parseDouble(scanner.nextLine().trim());
            if (!Double.isFinite(value)) throw new NumberFormatException();
            return value;
        } catch (NumberFormatException ex) {
            throw new IllegalArgumentException("Please enter a valid number.");
        }
    }
}
