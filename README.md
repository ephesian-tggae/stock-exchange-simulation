# Stock Exchange Simulation (Java)

## 📌 Overview
This project is a **Java-based stock exchange simulator**.  
It models **users, products, quotes, and orders** while supporting **real-time market updates**.  
The system demonstrates:
- **Object-Oriented Design (OOP)** principles
- **Design Patterns** (Observer, Factory)
- **Robust exception handling** for validation and integrity

---

## ⚙️ Features
- **Order Book Management**
    - Bid/Ask sides with quotes and tradables
    - Matching engine that executes trades
- **Design Patterns**
    - Observer Pattern → Market updates are published to subscribers
    - Factory Pattern → Centralized price creation and validation
- **User & Product Management**
    - Add/manage users and stock products
    - Subscribe/unsubscribe from market updates
- **Error Handling**
    - Custom exceptions: `UserNotFoundException`, `DataValidationException`, `InvalidPriceException`

---

## 🗂 Project Structure
src/  
Main.java               # Demo driver (runs the simulation)  
market/                 # Market logic & publisher  
prices/                 # Price + PriceFactory  
tradables/              # Orders, Quotes, Tradables  
user/                   # User + UserManager

---

## ▶️ Example Run
Running `Main.java` produces step-by-step console output like:

Setup: Initialize Products  
Setup: Initialize Users

Step A) Build up book sides with Quotes (no trades)  
*********** Current Market ***********
* TGT   $159.90x75 - $160.00x75 [$0.10]
**************************************  

Step B) Enter an Order that trades with the SELL side quotes  
FULL FILL: (BUY 100) COD BUY side order for TGT  
PARTIAL FILL: (SELL 43) ANA SELL side quote for TGT  
PARTIAL FILL: (SELL 57) BOB SELL side quote for TGT

---

## 🚀 Getting Started
1. Clone this repository:  
   git clone https://github.com/ephesian-tggae/stock-exchange-simulation.git  
   cd stock-exchange-simulation/src

2. Compile:  
   javac Main.java

3. Run:  
   java Main

---

## 📈 Future Improvements
- Add unit test coverage (JUnit)
- Expand order types and trading logic
- Add GUI or web front-end for visualization
- Support multiple exchanges or trading strategies  
