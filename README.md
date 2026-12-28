# dcit201-assignment1-java--22482413-
My DCIT Assignment Submission
Name: Bess Edudzi Doe-Dartey
Index Number: 22482413
Public repository link: https://github.com/Bessdoe/dcit201-assignment1-java--22482413-  


Expected resukts for q1
Valid deposit (8000): true
Invalid deposit (-50): false
Invalid deposit (0): false
Withdraw wrong PIN: false
Withdraw 500 (valid): true
Transfer 1500 Ama -> Kwame: true
Transfer to self (invalid): false
Transfer to null (invalid): false
Withdraw > balance (99999): false
Withdraw > daily limit (3500): false
Change PIN (wrong old): false
Change PIN (bad new format): false
Change PIN (valid): true
Caught invalid phone: Phone number must be 10 digits starting with 0.
Ama Mensah (024****567): GHS 6000.00 | txns: 3
Kwame Boateng (020****543): GHS 1500.00 | txns: 1

Reasons
No setBalance() or getPin(): Direct setters let callers bypass invariants, daily limits, and transaction counts, while a PIN getter leaks credentials instead of letting methods verify them.

Public balance risks: External code could forge balances, set negative amounts, evade DAILY_LIMIT, break transfer consistency, or block internal refactoring (such as switching to integer pesewas).


Expected results for q2
Reg: GR-1234-24 | Capacity: 15 | Route: Madina - Circle | 20 km Fare: GHS 21.00
Reg: GW-5678-23 | Capacity: 4 | A/C: Yes | 20 km Fare: GHS 48.00
Reg: AS-9012-22 | Capacity: 45 | Company: OA Travel & Tours | 20 km Fare: GHS 55.00
Reg: GT-3456-25 | Capacity: 32 | Company: VIP Jeoun | Wi-Fi: Yes | 20 km Fare: GHS 105.00

Vehicle
├── Trotro
├── Taxi
└── IntercityBus
    └── VipBus


Reasons
Compiler error
Taxi.java:XX: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
    public String getRegistrationNumber() {
                  ^
  overridden method is final
1 error

Marking a method final in Java prevents any subclass from overriding it. It guarantees that every Vehicle subclass returns its registration number using the exact same implementation defined in Vehicle—preventing subclasses like Taxi from altering or forging that identity.



Expected results for q3
=== Staff Payroll ===
STF-001 | Ama Mensah (Salaried): GHS 4500.00
STF-002 | Kojo Owusu (Hourly): GHS 4375.00
STF-003 | Abena Serwaa (Commission): GHS 3500.00
STF-004 | Yaw Boateng (Intern): GHS 1200.00

Total Payroll: GHS 13575.00

Bonus for Ama Mensah (default 10%): GHS 450.00
Bonus for Ama Mensah (15%): GHS 675.00

=== Staff Descriptions ===
Ama Mensah is on a fixed amount.
Kojo Owusu worked 170.0 hours.
Abena Serwaa sold GHS 30000.00.
Yaw Boateng is on a fixed amount.

Reasons
Compile-time vs. run-time polymorphism: Overloaded Payroll.calculateBonus(...) methods are chosen at compile time; overridden calculatePay(), getRole(), toString(), and instanceof checks in describe() resolve at runtime.

Why roles still match: Employee[] only sets the compile-time view, while the JVM uses dynamic dispatch on each object's actual runtime class to pick the right getRole() implementation.

Expected results for q4
=== Sending All Notifications ===
[SMS] Sent to 0241234567 | "Quiz at 10 AM in Room B2." | Cost: GHS 0.05
[SMS] Sent to 0559876543 | "Faculty notice: Your end-of-se..." | Cost: GHS 0.10
[SMS] FAILED: Invalid recipient '12345'
[EMAIL] Sent to student@dti.edu.gh | "Welcome to the new semester! P..." | Cost: GHS 0.00
[EMAIL] FAILED: Invalid recipient 'broken-email'
[PUSH] Sent to tok_98a7b6c5d4e3 | "New grade posted for Robotics." | Cost: GHS 0.00
[PUSH] FAILED: Invalid recipient 'short_tok'
Total Cost (valid notifications): GHS 0.15

=== Scheduling Valid Schedulable Notifications ===
[SMS] Scheduled for 2026-12-30 08:00 to 0241234567
[SMS] Scheduled for 2026-12-30 08:00 to 0559876543
[EMAIL] Scheduled for 2026-12-30 08:00 to student@dti.edu.gh

Reasons
Compiler error
NotificationTest.java:XX: error: Notification is abstract; cannot be instantiated
        Notification n = new Notification("0241234567", "Test");
                       ^
1 error

Why new Notification(...) fails: It is abstract with unimplemented methods (getChannel(), isValidRecipient(), getCost()), so Java blocks direct instantiation until a subclass implements them.

Abstract class vs. interface: Notification is an abstract class to share state (recipient, message) and the final send() template; Schedulable is an interface for an optional capability that only some channels (and unrelated types) support.




I used AI tools to help me understand the question and the syntax required for it
