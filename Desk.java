// Desk.java: the menu, where a person tries everything. The accounts are kept in one ArrayList of Account,
// savings accounts included: a SavingsAccount is an Account, so it fits in the same list.

import java.io.PrintStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Desk {
    static final String MENU = "1 List   2 Deposit   3 Withdraw   4 Interest   5 Statement   0 Exit";

    // Two made-up accounts to try things on.
    static List<Account> sampleAccounts() {
        List<Account> accounts = new ArrayList<>();
        SavingsAccount meera = new SavingsAccount("SB-1001", "Meera Nair", 3.5);
        meera.deposit(500000);
        Account kiran = new Account("CA-2001", "Kiran Das");
        kiran.deposit(1200000);
        accounts.add(meera);
        accounts.add(kiran);
        return accounts;
    }

    // The account with this number (any capitals), or null when there is none.
    static Account find(List<Account> accounts, String number) {
        for (Account account : accounts) {
            if (account.getNumber().equalsIgnoreCase(number.trim())) {
                return account;
            }
        }
        return null;
    }

    // Asks for an account number. When there is no such account it throws, so the menu says why and comes
    // back, where 1 lists the accounts.
    static Account askAccount(Scanner in, PrintStream out, List<Account> accounts) {
        out.print("Account number: ");
        Account account = find(accounts, in.nextLine());
        if (account == null) {
            throw new IllegalArgumentException("There is no account with that number. Choose 1 to see them.");
        }
        return account;
    }

    // Asks for an amount until it gets one Money.parse accepts.
    static long askAmount(Scanner in, PrintStream out) {
        while (true) {
            out.print("Amount in rupees: ");
            try {
                return Money.parse(in.nextLine());
            } catch (IllegalArgumentException e) {
                out.println(e.getMessage());
            }
        }
    }

    // printStatement prints an account's history: a header, then one line per transaction.
    static void printStatement(Account account, PrintStream out) {
        out.println("Statement for " + account.getNumber() + ", " + account.getHolder());
        out.printf("%-12s %14s %14s%n", "", "Amount", "Balance");
        if (account.getTransactions().isEmpty()) {
            out.println("No transactions yet.");
            return;
        }
        for (Transaction t : account.getTransactions()) {
            long amount = Transaction.WITHDRAWAL.equals(t.kind()) ? -t.amount() : t.amount();
            out.printf("%-12s %14s %14s%n", t.kind(), Money.format(amount), Money.format(t.balanceAfter()));
        }
        // TODO 7: go through account.getTransactions() with a for-each loop. For each one, print a line with
        // out.printf("%-12s %14s %14s%n", ...): its kind(), its amount() with Money.format, and its
        // balanceAfter() with Money.format. A withdrawal's amount is shown with a minus sign: use
        // Money.format(-t.amount()) when t.kind() equals Transaction.WITHDRAWAL. When there are no
        // transactions, print "No transactions yet." instead.
    }

    // run: the menu loop. It shows the menu, reads a choice and does it, until 0 or the end of the input.
    static void run(Scanner in, PrintStream out, List<Account> accounts) {
        out.println("Pocket Bank: accounts in rupees, made up for practice.");
        while (true) {
            out.println();
            out.println(MENU);
            out.print("Choose 0-5: ");
            if (!in.hasNextLine()) {
                return;
            }
            String choice = in.nextLine().trim();
            try {
                // TODO 8: a switch on choice. "1": print each account (println uses its toString()).
                // "2": askAccount, askAmount, deposit, then print "Done. The balance is " and the new
                // balance with Money.format. "3": the same with withdraw. "4": for each account, if it is a
                // SavingsAccount, call addMonthlyInterest() and print its number and the interest added:
                // if (account instanceof SavingsAccount savings) both tests it and names it savings.
                // "5": askAccount, then printStatement. "0": print "Goodbye." and return.
                // default: print "Choose a number from 0 to 5.".
                switch (choice) {
                    case "1":
                        for (Account account : accounts) out.println(account);
                        break;
                    case "2": {
                        Account account = askAccount(in, out, accounts);
                        account.deposit(askAmount(in, out));
                        out.println("Done. The balance is " + Money.format(account.getBalance()) + ".");
                        break;
                    }
                    case "3": {
                        Account account = askAccount(in, out, accounts);
                        account.withdraw(askAmount(in, out));
                        out.println("Done. The balance is " + Money.format(account.getBalance()) + ".");
                        break;
                    }
                    case "4":
                        for (Account account : accounts) {
                            if (account instanceof SavingsAccount savings) {
                                long interest = savings.addMonthlyInterest();
                                out.println(account.getNumber() + " interest added: " + Money.format(interest));
                            }
                        }
                        break;
                    case "5":
                        printStatement(askAccount(in, out, accounts), out);
                        break;
                    case "0":
                        out.println("Goodbye.");
                        return;
                    default:
                        out.println("Choose a number from 0 to 5.");
                }
            } catch (IllegalArgumentException e) {
                out.println("Not done: " + e.getMessage());
            }
        }
    }
}
