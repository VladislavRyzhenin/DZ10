package ryzhenin.dz10;

import org.springframework.stereotype.Service;

@Service
public class AtmService {
    private final AccountRepository repository;

    public AtmService(AccountRepository repository) {
        this.repository = repository;
    }

    public double checkBalance(String cardNumber) {
        return repository.getBalance(cardNumber);
    }

    public boolean withdrawMoney(String cardNumber, double amount) {
        double current = repository.getBalance(cardNumber);
        if (current >= amount) {
            repository.withdraw(cardNumber, amount);
            return true;
        }
        return false;
    }

    public void depositMoney(String cardNumber, double amount) {
        repository.deposit(cardNumber, amount);
    }
}