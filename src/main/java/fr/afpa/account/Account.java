package fr.afpa.account;

/**
 * Classe représentant un compte bancaire
 */
public class Account {
    // TODO à compléter
    private String iBan;
    private int balance;
    private int overdraftAuthorization;

    public Account(int balance, int overdraftAuthorization, String iBan) {
        this.iBan = iBan;
        this.balance = balance;
        this.overdraftAuthorization = overdraftAuthorization;
    }

    public String getiBan() {
        return iBan;
    }

    public int getBalance() {
        return balance;
    }

    public int getOverdraftAuthorization() {
        return overdraftAuthorization;
    }

    public void setBalance(int balance) {
        this.balance = balance;
    }

    public void setiBan(String iBan) {
        this.iBan = iBan;
    }

    public void setOverdraftAuthorization(int overdraftAuthorization) {
        this.overdraftAuthorization = overdraftAuthorization;
    }

    public int addMoney(int amount) {
        balance = balance + amount;
        return balance;
    }

    public static boolean checkIban(String stringToCheck) {
        String iban = "";

        for (int i = 0; i < stringToCheck.length(); i++) {
            char c = stringToCheck.charAt(i);
            if (c != ' ' && c != '-') {
                iban += c;
            }
        }

        if (iban.length() < 4) {
            return false;
        }

        String rearrangedIban = "";
        for (int i = 4; i < iban.length(); i++) {
            rearrangedIban += iban.charAt(i);
        }
        for (int i = 0; i < 4; i++) {
            rearrangedIban += iban.charAt(i);
        }
        int remainder = 0;

        for (int i = 0; i < rearrangedIban.length(); i++) {
            char c = rearrangedIban.charAt(i);
            String value = "";
            if (c >= 'A' && c <= 'Z') {
                value = Integer.toString(c - 'A' + 10);
            } else if (c >= '0' && c <= '9') {
                value = Character.toString(c);
            } else {
                return false;
            }
            for (int j = 0; j < value.length(); j++) {
                int digit = value.charAt(j) - '0';
                remainder = (remainder * 10 + digit) % 97;
            }
        }
        return remainder == 1;
    }

    public int removeMoney(int amount) {
        if (balance - amount >= -overdraftAuthorization) {
            balance = balance - amount;
        } else {
            System.out.println("Transaction impossible, solde insuffisant.");
        }

        return balance;
    }

    public void transfer(Account otherAccount, int amount) {
        int oldBalance = balance;
        removeMoney(amount);
        if (oldBalance != balance) {
            otherAccount.addMoney(amount);
            System.out.println("Le transfert a été réalisé correctement.");
        }
        if (oldBalance == balance) {
            System.out.println("Le transfert a été annulé.");
        }

    }

    @Override
    public String toString() {

        return "IBAN: " + iBan + " Vous avez: " + balance + "€ et un découvert de " + overdraftAuthorization;
    }

}
