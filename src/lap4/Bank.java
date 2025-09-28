package lap4;
import java.util.ArrayList;
/**
 * @description:  Bank.java - mô tả ngắn gọn chức năng của lớp này
 * @author:       Bui Khanh Huyen - 24653521
 * @version:      1.0
 * @created:      28 Sept 2025 18:08:13
 */

public class Bank {
	private String name;
    private ArrayList<BankAccount> accounts;
    private int maxAccounts;

    public Bank() {
        this.name = "Default Bank";
        this.maxAccounts = 100;
        this.accounts = new ArrayList<>();

}
    public Bank(String name, int numberOfAccounts) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("The bank name must not be null");
        }
        if (numberOfAccounts <= 0) {
            throw new IllegalArgumentException("Number of accounts must be greater than 0");
        }
        this.name = name;
        this.maxAccounts = numberOfAccounts;
        this.accounts = new ArrayList<>();
    }

    public void addNew(String accountNumber, String accountName, double balance) {
        if (accounts.size() >= maxAccounts) {
            throw new IllegalArgumentException("Bank is full");
        }
        for (BankAccount acc : accounts) {
            if (acc.getAccountNumber().equals(accountNumber)) {
                throw new IllegalArgumentException("Account number already exists");
            }
        }
        BankAccount newAcc = new BankAccount(accountNumber, accountName, balance);
        accounts.add(newAcc);
    }

    public BankAccount find(String accountNumber) {
        for (BankAccount acc : accounts) {
            if (acc.getAccountNumber().equals(accountNumber)) {
                return acc;
            }
        }
        return null;
    }

    public double getTotalBalance() {
        double total = 0;
        for (BankAccount acc : accounts) {
            total += acc.getBalance();
        }
        return total;
    }

    public int getNumberOfAccounts() {
        return accounts.size();
    }

    public BankAccount[] getAccounts() {
        return accounts.toArray(new BankAccount[0]);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("The bank name must not be null");
        }
        this.name = name;
    }
}
