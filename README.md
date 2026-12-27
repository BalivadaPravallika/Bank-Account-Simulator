# Pocket Bank

A Java console simulation for Workora Java Development Task 2. It supports deposits, withdrawals, monthly savings interest and transaction statements. All accounts are fictional.

## Requirements

Java JDK 17 or newer. Amounts are stored as whole paise (100 paise = 1 rupee).

## Build and run

Open a terminal in this folder and run:

```powershell
javac -d out *.java
java -cp out PocketBank
```

To run the included checks after building:

```powershell
java -cp out Check
```

## Classes

Account keeps its number, holder, balance and transaction list private. Deposits and withdrawals validate amounts and record changes. SavingsAccount extends Account with monthly interest and a minimum balance of Rs 1000.00 for withdrawals. Each Transaction records its kind, amount and resulting balance. Money parses and formats rupees, while Desk handles the menu and statements. PocketBank starts the program.

## Menu

- 1 — List accounts
- 2 — Deposit money
- 3 — Withdraw money
- 4 — Add monthly interest to savings accounts
- 5 — Show an account statement
- 0 — Exit

## Testing

Run the included Check program to verify account operations and menu behavior. For a manual test, list the accounts, make a deposit, then view the statement.

## Personal reflection

Add a few sentences in your own words about what you learned and what you found challenging.
