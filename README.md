# DCIT 201 Assignment 1: OOP Principles in Java

**Name:** Anim Stephen  
**Student ID:** 22477966  
**Repository:** https://github.com/StephenAnim/dcit201-assignment1-java-22477966

## How to run

Java 16 or newer is needed.

### q1-encapsulation

```
cd q1-encapsulation
javac *.java
java WalletTest
```

### q2-inheritance

```
cd q2-inheritance
javac *.java
java VehicleTest
```

### q3-polymorphism

```
cd q3-polymorphism
javac *.java
java PayrollTest
```

### q4-abstraction

```
cd q4-abstraction
javac *.java
java NotificationTest
```

## Output

### q1-encapsulation

```
Valid deposit of 8000: true
Invalid deposit of -50: false
Withdraw with wrong PIN: false
Withdraw 200: true
Transfer 300 to Kofi: true
Transfer to same wallet: false
Transfer to null: false
Kofi withdraws more than balance: false
Withdraw 4600 (breaks daily limit): false
Change PIN with wrong old PIN: false
Change PIN to 12ab: false
Change PIN to 4321: true
Old PIN after change: false
New PIN after change: true
Invalid phone caught: Phone number must be 10 digits starting with 0
Invalid PIN caught: PIN must be exactly 4 digits
Ama Mensah (024****567): GHS 7490.00 | transactions: 4
Kofi Boateng (020****543): GHS 300.00 | transactions: 1
```

### q2-inheritance

```
Reg: GR-1234-24 | Capacity: 15 | Route: Madina - Circle
Fare for 20 km: GHS 19.00
Reg: GT-5678-23 | Capacity: 4 | A/C: Yes
Fare for 20 km: GHS 42.00
Reg: AS-2468-22 | Capacity: 45 | Company: VIP Jeoun
Fare for 20 km: GHS 50.00
Reg: GW-1357-25 | Capacity: 30 | Company: STC | Wi-Fi: Yes
Fare for 20 km: GHS 75.00
```

### q3-polymorphism

```
S001 | Efua Owusu | Salaried | GHS 4500.00
S002 | Yaw Asante | Hourly | GHS 4375.00
S003 | Akosua Darko | Commission | GHS 3500.00
S004 | Kwame Addo | Intern | GHS 1200.00
Total payroll: GHS 13575.00
Default bonus for Efua Owusu: GHS 450.00
15% bonus for Efua Owusu: GHS 675.00
Efua Owusu is on a fixed amount
Yaw Asante worked 170.0 hours
Akosua Darko sold GHS 30000.00
Kwame Addo is on a fixed amount
```

### q4-abstraction

```
SMS to 0241234567: Lecture moved to JQB 23. (GHS 0.05)
Email to student@st.ug.edu.gh: Your mid-semester timetable is... (GHS 0.00)
Push to tok_abc123xyz: Assignment 1 is due soon. (GHS 0.00)
FAILED: invalid SMS recipient: 12345
SMS to 0209876543: Reminder: register your course... (GHS 0.10)
Total cost: GHS 0.15
SMS to 0241234567 scheduled for 2026-12-28 09:00
Email to student@st.ug.edu.gh scheduled for 2026-12-28 09:00
SMS to 0209876543 scheduled for 2026-12-28 09:00
```

## In your README

### Question 1: Encapsulation

There is no `setBalance()` because the balance should only change through `deposit`, `withdraw` and `transfer`, which check the rules first. A setter would let any code set any amount and skip the PIN, the daily limit and the transaction count. There is no `getPin()` because the PIN is a secret. The class only needs to check a PIN that is given to it, never to hand it out.

If `balance` were public, any code could write `wallet.balance = 1000000;` or make it negative. Money could be created or removed with no PIN and no record, and the class could no longer guarantee that its data is valid.

### Question 2: Inheritance

```
Vehicle
|-- Trotro
|-- Taxi
|-- IntercityBus
    |-- VipBus
```

Compiler error after trying to override `getRegistrationNumber()` in `Taxi`:

```
Taxi.java:25: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
    public String getRegistrationNumber() {
                  ^
  overridden method is final
1 error
```

`getRegistrationNumber()` is declared `final` in `Vehicle`, so no subclass may override it. This guarantees that every vehicle reports the registration number it was created with.

### Question 3: Polymorphism

**Compile-time polymorphism** is the overloading of `calculateBonus(Employee)` and `calculateBonus(Employee, double)` in `Payroll`. The compiler picks the method from the number and types of the arguments.

**Run-time polymorphism** is the overriding of `calculatePay()` and `getRole()` in the subclasses. It is used when `totalPayroll`, `calculateBonus` and `toString` call these methods.

Each employee prints the correct role although the array type is `Employee[]` because Java uses dynamic method dispatch. The array type decides which methods may be called, but the actual class of the object decides which version runs.

### Question 4: Abstraction

Compiler error after adding `new Notification("a", "b")` to `main`:

```
NotificationTest.java:5: error: Notification is abstract; cannot be instantiated
        Notification n = new Notification("a", "b");
                         ^
1 error
```

`Notification` is abstract: it declares methods with no body, so Java does not allow an object of it to be created. We create a subclass such as `SmsNotification` instead.

`Notification` is an abstract class because all notifications share state (`recipient`, `message`), a constructor, getters and the same `send()` steps. `Schedulable` is an interface because it only describes an ability that some notifications have. SMS and email can be scheduled but push cannot, and a class can implement an interface while already extending another class.

## Use of AI

I used Claude, an AI tool made by Anthropic, to write the Java code and the README answers.
