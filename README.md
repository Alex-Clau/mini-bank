# Mini Bank - Practice App

## Architecture
* **Pattern:** Layered architecture with domain separation.
* **Layout:** Multi-module structure designed for strict separation of concerns and decoupling.

![Architecture.png](docs/Architecture.png)
![Relational Diagram.png](docs/Relational%20Diagram.png)

## Main Flows
* Users can hold multiple accounts at the bank.
* Accounts are classified as either **Savings** or **Checking** (for everyday transactions).
* Users can manage their own accounts (create / delete) and perform standard operations (withdraw, deposit, transfer).
* Users can transfer money from their account to another user's account.
* Users can schedule payments to an account for a specific future date.
* Admins have the ability to check other users' activity.

## Modules

### 1. Core
* Contains all central business logic and domain rules.

### 2. Common
* Holds shared logic utilized across multiple boundaries (e.g., `AbstractEntity`, date mappers).

### 3. Ledger
* **Transactions Log:** A dedicated database entity tracking the exact movement of money for each account ("what money moved").
* **Activity Trails:** An audit log capturing "who did what, and when". Currently logging to the console, designed as a future Admin-facing feature.
* **Background Systems:** Contains the Notification system (interacting exclusively with accounts/transactions) and the `BalanceSummaryJob` for calculating statistics.

### 4. System
* **Security & Configuration:** Manages `JwtFilter`, `SecurityConfig`, and `AuthService`.
* **Role Based Authentication**
* **Entities:** Manages `RefreshToken` logic and a minimal `System_user` entity (storing only name and email for authentication context).