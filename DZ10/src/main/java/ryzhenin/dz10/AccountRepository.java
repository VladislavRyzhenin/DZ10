package ryzhenin.dz10;

import org.springframework.stereotype.Repository;
import java.util.HashMap;
import java.util.Map;

@Repository
public class AccountRepository {
    private Map<String, Double> accounts = new HashMap<>();

    public AccountRepository() {
        accounts.put("1111", 5000.0);
    }

    public double getBalance(String cardNumber) {
        return accounts.getOrDefault(cardNumber, 0.0);
    }

    public void withdraw(String cardNumber, double amount) {
        double newBalance = accounts.get(cardNumber) - amount;
        accounts.put(cardNumber, newBalance);
    }

    public void deposit(String cardNumber, double amount) {
        double current = accounts.getOrDefault(cardNumber, 0.0);
        accounts.put(cardNumber, current + amount);
    }
}