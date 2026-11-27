package service;

import exceptions.AccountNotFoundException;
import exceptions.InsufficientFundsException;
import model.*;
import repository.Repository;

import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

public class BankService implements Transferable {
    private final List<Account> accounts = new ArrayList<>();
    private final Set<String> accountIds = new HashSet<>();
    private final Map<String, Account> accountMap = new HashMap<>();
    private final List<Transaction> transactions = new ArrayList<>();
    private final Repository<Account> accountRepository;
    private final Repository<Transaction> transactionRepository;

    public BankService(Repository<Account> accountRepository,
                       Repository<Transaction> transactionRepository) {
        this.accountRepository = accountRepository;
        this.transactionRepository = transactionRepository;
    }

    public void loadData() {
        accounts.clear();
        accountIds.clear();
        accountMap.clear();
        transactions.clear();

        for (Account account : accountRepository.findAll()) {
            accounts.add(account);
            accountIds.add(account.getId());
            accountMap.put(account.getId(), account);
        }
        transactions.addAll(transactionRepository.findAll());
    }

    public void saveData() {
        accountRepository.saveAll(accounts);
        transactionRepository.saveAll(transactions);
    }

    public void addAccount(Account account) {
        if (accountIds.contains(account.getId())) {
            throw new IllegalArgumentException("An account with this ID already exists.");
        }
        accounts.add(account);
        accountIds.add(account.getId());
        accountMap.put(account.getId(), account);
    }

    public Account findAccount(String id) throws AccountNotFoundException {
        Account account = accountMap.get(id);
        if (account == null) throw new AccountNotFoundException("Account not found: " + id);
        return account;
    }

    public void deposit(String id, double amount) throws AccountNotFoundException {
        Account account = findAccount(id);
        account.deposit(amount);
        addTransaction("DEPOSIT", "-", id, amount);
    }

    public void withdraw(String id, double amount)
            throws AccountNotFoundException, InsufficientFundsException {
        Account account = findAccount(id);
        try {
            account.withdraw(amount);
        } catch (IllegalArgumentException ex) {
            throw new InsufficientFundsException(ex.getMessage());
        }
        addTransaction("WITHDRAW", id, "-", amount);
    }

    @Override
    public void transfer(String fromId, String toId, double amount)
            throws AccountNotFoundException, InsufficientFundsException {
        if (amount <= 0) throw new IllegalArgumentException("Amount must be greater than zero.");
        Account from = findAccount(fromId);
        Account to = findAccount(toId);
        try {
            from.withdraw(amount);
        } catch (IllegalArgumentException ex) {
            throw new InsufficientFundsException(ex.getMessage());
        }
        to.deposit(amount);
        addTransaction("TRANSFER", fromId, toId, amount);
    }

    public void applyInterest(String id) throws AccountNotFoundException {
        Account account = findAccount(id);
        if (!(account instanceof InterestBearing)) {
            throw new IllegalArgumentException("This account does not earn interest.");
        }
        ((InterestBearing) account).applyInterest();
        addTransaction("INTEREST", "-", id, account.getBalance());
    }

    private void addTransaction(String type, String from, String to, double amount) {
        transactions.add(new Transaction(UUID.randomUUID().toString().substring(0, 8),
                type, from, to, amount, LocalDateTime.now()));
    }

    public List<Account> getAccounts() {
        return new ArrayList<>(accounts);
    }

    public List<Transaction> getTransactions() {
        return new ArrayList<>(transactions);
    }

    // Stream pipeline 1: search accounts by owner.
    public List<Account> searchByOwner(String keyword) {
        return accounts.stream()
                .filter(a -> a.getOwner().toLowerCase().contains(keyword.toLowerCase()))
                .collect(Collectors.toList());
    }

    // Stream pipeline 2: sort accounts by balance.
    public List<Account> getAccountsSortedByBalance() {
        return accounts.stream()
                .sorted(Comparator.comparingDouble(Account::getBalance).reversed())
                .collect(Collectors.toList());
    }

    // Stream pipeline 3: calculate total money across all accounts.
    public double getTotalBalance() {
        return accounts.stream().mapToDouble(Account::getBalance).sum();
    }

    public List<Transaction> getTransactionsForAccount(String accountId) {
        return transactions.stream()
                .filter(t -> t.getFromAccount().equals(accountId) || t.getToAccount().equals(accountId))
                .sorted(Comparator.comparing(Transaction::getDateTime).reversed())
                .collect(Collectors.toList());
    }
}
