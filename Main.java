public class Main {
    public static void main(String[] args) {
        BankAccount account = new BankAccount("KZ123456789", "Zhangir", 10_000.0);

        account.deposit(5_000.0);
        account.withdraw(3_200.0);

        System.out.println("Владелец: " + account.getOwnerName());
        System.out.println("Баланс: " + account.getBalance());

        // Пример защиты данных: попытка снять больше, чем есть на счёте
        try {
            account.withdraw(50_000.0);
        } catch (IllegalArgumentException e) {
            System.out.println("Операция отклонена: " + e.getMessage());
        }
    }
}

class BankAccount {
    private final String accountNumber;
    private String ownerName;
    private double balance;

    public BankAccount(String accountNumber, String ownerName, double initialDeposit) {
        if (accountNumber == null || accountNumber.isBlank()) {
            throw new IllegalArgumentException("Номер счёта не может быть пустым");
        }
        if (initialDeposit < 0) {
            throw new IllegalArgumentException("Начальный баланс не может быть отрицательным");
        }

        this.accountNumber = accountNumber;
        this.ownerName = validateOwnerName(ownerName);
        this.balance = initialDeposit;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public void setOwnerName(String ownerName) {
        this.ownerName = validateOwnerName(ownerName);
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        validatePositiveAmount(amount, "Сумма пополнения");
        balance += amount;
    }

    public void withdraw(double amount) {
        validatePositiveAmount(amount, "Сумма снятия");
        if (amount > balance) {
            throw new IllegalArgumentException("Недостаточно средств на счёте");
        }
        balance -= amount;
    }

    private String validateOwnerName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Имя владельца не может быть пустым");
        }
        return name.trim();
    }

    private void validatePositiveAmount(double amount, String fieldName) {
        if (Double.isNaN(amount) || Double.isInfinite(amount) || amount <= 0) {
            throw new IllegalArgumentException(fieldName + " должна быть больше нуля");
        }
    }
}