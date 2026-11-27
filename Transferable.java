package service;

import exceptions.AccountNotFoundException;
import exceptions.InsufficientFundsException;

public interface Transferable {
    void transfer(String fromId, String toId, double amount)
            throws AccountNotFoundException, InsufficientFundsException;
}
