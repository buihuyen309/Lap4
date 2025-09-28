package lap4;

/**
 * @description:  BankAccount.java - mô tả ngắn gọn chức năng của lớp này
 * @author:       Bui Khanh Huyen - 24653521
 * @version:      1.0
 * @created:      28 Sept 2025 18:04:20
 */

public class BankAccount {
	private String accountNumber;
    private String ownerName;
    private double balance;
    
	public BankAccount() {
		this.accountNumber = "0000-0000-0000";
		this.ownerName = "No Name";
		this.balance = 0.0;
	}

	 public BankAccount(String accountNumber, String ownerName, double balance) {
	        if (accountNumber == null || accountNumber.trim().isEmpty()) {
	            throw new IllegalArgumentException("The account number must not be null");
	        }
	        if (ownerName == null || ownerName.trim().isEmpty()) {
	            throw new IllegalArgumentException("The owner name must not be null");
	        }
	        if (balance < 0) {
	            throw new IllegalArgumentException("Balance must be greater than or equal to 0");
	        }
	        this.accountNumber = accountNumber;
	        this.ownerName = ownerName;
	        this.balance = balance;
	    }

	    public void deposit(double amount) {
	        if (amount <= 0) {
	            throw new IllegalArgumentException("Amount must be greater than 0");
	        }
	        balance += amount;
	    }

	    public void withdraw(double amount) {
	        if (amount <= 0 || amount > balance) {
	            throw new IllegalArgumentException("Amount must be greater than 0 and less than or equal to balance");
	        }
	        balance -= amount;
	    }

	    public double getBalance() {
	        return balance;
	    }

	    public void transfer(BankAccount other, double amount) {
	        this.withdraw(amount);
	        other.deposit(amount);
	    }

	    public String getAccountNumber() {
	        return accountNumber;
	    }

	    public void setAccountNumber(String accountNumber) {
	        if (accountNumber == null || accountNumber.trim().isEmpty()) {
	            throw new IllegalArgumentException("The account number must not be null");
	        }
	        this.accountNumber = accountNumber;
	    }

	    public String getOwnerName() {
	        return ownerName;
	    }

	    public void setOwnerName(String ownerName) {
	        if (ownerName == null || ownerName.trim().isEmpty()) {
	            throw new IllegalArgumentException("The owner name must not be null");
	        }
	        this.ownerName = ownerName;
	    }

	    @Override
	    public String toString() {
	        return "AccountNumber: " + accountNumber +
	                ", Owner: " + ownerName +
	                ", Balance: " + balance;
	    }
    
    

}
