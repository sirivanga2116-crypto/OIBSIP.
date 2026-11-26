# ATM Interface (Java)

Console-based ATM simulation built with Object-Oriented Java.

## Features
- Login with User ID and PIN (access denied after 3 wrong attempts)
- Transaction History (stored in an ArrayList)
- Withdraw, Deposit, Transfer between accounts
- "Insufficient Funds" check for withdraw and transfer
- Input validation (no crashes on bad input)

## Classes
| Class | Role |
|---|---|
| Main | Creates sample accounts and starts the ATM |
| ATM | Menu, login logic and user interaction |
| Bank | Stores accounts, login check, transfers |
| Account | Balance, PIN, transaction list |
| Transaction | One record: type, amount, time, details |

## How to Run
```
javac *.java
java Main
```

## Sample Accounts
| User ID | PIN | Balance |
|---|---|---|
| user1 | 1234 | Rs. 5000 |
| user2 | 4321 | Rs. 3000 |

## Screenshots
Add your screenshots here.## Screenshots

| Feature | Screenshot |
|---|---|
| Login and menu | ![Login](Screenshots/01-login-menu.png) |
| Deposit | ![Deposit](Screenshots/02-deposit.png) |
| Withdraw | ![Withdraw](Screenshots/03-withdraw.png) |
| Transfer | ![Transfer](Screenshots/04-transfer.png) |
| History and quit | ![History](Screenshots/05-history-quit.png) |