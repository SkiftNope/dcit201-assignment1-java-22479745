# DCIT 201 Assignment 1 – Object-Oriented Programming in Java

**Name:** Ralph Caesar Johnson Jnr.  
**Student ID:** 22479745  
**Course:** DCIT 201 – Programming I  
**Academic Year:** 2026/2027
**GitHub Repository:** https://github.com/SkiftNope/dcit201-assignment1-java-22479745 

## Project Overview

This project demonstrates the four fundamental principles of Object-Oriented Programming (OOP) in Java:

1. **Encapsulation** that is Mobile Money Wallet
2. **Inheritance** that is Transport Fares
3. **Polymorphism** that is Staff Payroll
4. **Abstraction** that is Student Notification Service

Each question has its own folder and includes a test program which shows the required functionality to be demonstrated.

## Project Structure

```text
dcit201-assignment1-java-22479745/
│
├── .gitignore
├── .gitattributes
├── README.md
│
└── src/
    ├── Main.java
    ├── q1-encapsulation/
    ├── q2-inheritance/
    ├── q3-polymorphism/
    └── q4-abstraction/
```

Each question folder contains the Java source files and its corresponding test class.

## How to Compile and Run

Each question is independent and can be compiled and run separately from the project root directory.

### Question 1 – Encapsulation

```powershell
javac src/q1-encapsulation/*.java
java -cp src/q1-encapsulation WalletTest
```

### Question 2 – Inheritance

```powershell
javac src/q2-inheritance/*.java
java -cp src/q2-inheritance VehicleTest
```

### Question 3 – Polymorphism

```powershell
javac src/q3-polymorphism/*.java
java -cp src/q3-polymorphism PayrollTest
```

### Question 4 – Abstraction

```powershell
javac src/q4-abstraction/*.java
java -cp src/q4-abstraction NotificationTest
```

## Question 1 – Encapsulation

### README Questions

**1. Why does the class have no `setBalance()` and no `getPin()`?**

The class has no `setBalance()` because the balance should only change through controlled methods such as `deposit()`, `withdraw()` and `transfer()`. This makes sure that every transaction follows the wallet's rules.

It has no `getPin()` because the PIN is private and confidential. Exposing it would let other parts of the program to access sensitive informations.

**2. What could go wrong if balance were public?**

If balance were public, any part of the program could change it directly without following the wallet's rules. For example, someone could assign a negative balance or increase the balance without making a valid deposit. This would disturb the security and reliability of the wallet.

### Program Output

```text
Valid deposit: true
Invalid deposit: false
Wrong PIN withdrawal: false
Successful withdrawal: true
Transfer: true
Insufficient balance: false
Daily limit exceeded: false
PIN changed: true
Invalid phone caught: Invalid phone number
Ama Mensah (024****567): GHS 5500.00
Kojo Boateng (020****543): GHS 500.00
```

## Question 2 – Inheritance

### Program Output

```text
Reg: GR-1234-24 | Capacity: 15
Fare for 20 km: GHS 35.00

Reg: GT-2222-24 | Capacity: 15 | Route: Legon to Madina
Fare for 20 km: GHS 20.00

Reg: GW-3333-24 | Capacity: 4 | A/C: true
Fare for 20 km: GHS 48.00

Reg: AS-4444-24 | Capacity: 45 | Company: STC
Fare for 20 km: GHS 50.00

Reg: ER-5555-24 | Capacity: 40 | Company: VIP | Wi-Fi: true
Fare for 20 km: GHS 82.50
```
### README Questions

**1. Class Hierarchy**

```text
             Vehicle
                |
      +---------+---------+
      |         |         |
    Trotro     Taxi   IntercityBus
                          |
                        VipBus
```

The `Vehicle` class is the parent class. `Trotro`, `Taxi` and `IntercityBus` inherit from it. `VipBus` inherits from `IntercityBus`.

**2. Why can't `getRegistrationNumber()` be overridden in Taxi?**

The `getRegistrationNumber()` method is declared `final` in the `Vehicle` class. And in Java, a final method cannot be overridden by a subclass.

Therefore, attempting to override it in `Taxi` would lead to getting a compilation error.

**Compiler Error When Overriding `getRegistrationNumber()`**

When I attempted to override `getRegistrationNumber()` in the `Taxi` class, Java produced the following compiler error:

```text
Taxi.java:36: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
    public String getRegistrationNumber() {
                  ^
  overridden method is final
1 error
```

**Explanation:**

The error occurs because `getRegistrationNumber()` is declared as `final` in the `Vehicle` class. Java does not allow a subclass to override a final method. This protects the method from being changed by subclasses such as `Taxi`.


## Question 3 – Polymorphism

### Program Output

```text
E01 | Ama | Salaried | GHS 4000.00
Ama is on a fixed amount

E02 | Kojo | Hourly | GHS 3500.00
Kojo worked 170.0 hours

E03 | Esi | Commission | GHS 2500.00
Esi sold GHS 10000.0

E04 | Yaw | Intern | GHS 1200.00
Yaw is on a fixed amount

Total payroll: GHS 11200.00
Default bonus: GHS 400.00
15% bonus: GHS 600.00
```
### README Questions

**1. Which parts of the code show compile-time polymorphism and runtime polymorphism?**

Compile-time polymorphism is demonstrated through method overloading in the `Payroll` class. The `calculateBonus()` method has two versions: one accepts an `Employee` object and the other accepts an `Employee` object and a percentage. Java determines which method to call based on the arguments supplied.

Runtime polymorphism is demonstrated through method overriding in the employee subclasses. Classes such as `HourlyEmployee`, `CommissionEmployee` and `Intern` override methods inherited from `Employee`. Java determines which implementation to execute at runtime based on the actual object.

**2. Why does each employee print the correct role even though the array type is `Employee[]`?**

The array stores different subclass objects using the common parent type `Employee`. When `toString()` calls `getRole()` and `calculatePay()`, Java uses dynamic method dispatch to execute the overridden methods belonging to each object's actual class. This allows every employee to display the correct role and pay.


## Question 4 – Abstraction

### Program Output

```text
SENDING NOTIFICATIONS...
SMS to 0244784567 | Welcome to our student notific... | Cost: GHS 0.05
EMAIL to kwesi@gmail.com | Your registration was successf... | Cost: GHS 0.00
PUSH to tok_12345678 | You have a new assignment. | Cost: GHS 0.00
FAILED: Invalid recipient
SMS to 0244784567 | This is a long SMS message cre... | Cost: GHS 0.10

Total notification cost: GHS 0.15

SCHEDULING NOTIFICATIONS...
SMS to 0244784567 scheduled for 2027-01-15 09:00
EMAIL scheduled for 2027-01-15 09:00 to kwesi@gmail.com
SMS to 0244784567 scheduled for 2027-01-15 09:00

Notification testing completed.
```
### Why Notification Cannot Be Instantiated

**Compiler Error:**

```text
Notification is abstract; cannot be instantiated
```

**Explanation:**

The `Notification` class is declared as abstract. Abstract classes cannot be instantiated directly in Java. They are designed to serve as parent classes for other classes.

This ensures that objects are created using specific notification types such as `SmsNotification`, `EmailNotification` and `PushNotification`, which provide their own implementations of the abstract methods.

### Why Notification Is an Abstract Class but Schedulable Is an Interface

`Notification` is an abstract class because SMS, email and push notifications share common properties and behaviours, such as recipient, message and sending. However, each notification type implements its own channel, recipient validation and cost calculation.

`Schedulable` is an interface because scheduling is a capability that only certain notification types need to support. SMS and email notifications implement it, while push notifications do not.

Using an interface allows classes to implement optional behaviours without forcing every notification type to support scheduling.

## AI Tool Usage

ChatGPT was used as an AI assistance tool during this assignment. It helped generate some portions of the Java source code, explain Object-Oriented Programming concepts, troubleshoot errors and organise the README documentation.

I reviewed the code, compiled and ran the programs, and used the outputs to check the functionality of the different implementations. The tool was also used to support my understanding of the Java concepts demonstrated in the assignment.