### Question 1: Encapsulation

**Why does `MoMoWallet` have no `setBalance()` method?**

The class does not have a `setBalance()` method because the balance should only change through controlled operations such as `deposit()`, `withdraw()`, and `transfer()`. This protects the wallet from unauthorized or invalid changes to its balance.

**Why does `MoMoWallet` have no `getPin()` method?**

The class does not have a `getPin()` method because the PIN is confidential information. Making it accessible could expose the user's security credentials and allow unauthorized people to access the wallet.

**What could go wrong if `balance` were public?**

If `balance` were public, other classes could directly change its value without following the wallet's rules. For example, someone could set the balance to a negative amount, increase it without making a deposit, or bypass withdrawal limits. Keeping it private protects the integrity of the wallet.


### Question 2: Inheritance – Transport Fares

#### Class Hierarchy

The class hierarchy for the transport fare system is:

```text
                 Vehicle
                /   |    \
               /    |     \
          Trotro   Taxi   IntercityBus
                              |
                              |
                            VipBus
```

#### Explanation of the Class Hierarchy

- `Vehicle` is the parent class containing common vehicle properties and methods.
- `Trotro`, `Taxi`, and `IntercityBus` inherit from `Vehicle`.
- `VipBus` inherits from `IntercityBus` and indirectly inherits from `Vehicle`.

#### Why getRegistrationNumber() Cannot Be Overridden

In the `Vehicle` class, the `getRegistrationNumber()` method is declared using the `final` keyword:

```java
public final String getRegistrationNumber() {
    return registrationNumber;
}
```

The `final` keyword prevents subclasses from overriding this method.

When I attempted to override it in the `Taxi` class, the Java compiler produced an error similar to:

```text
getRegistrationNumber() in Taxi cannot override
getRegistrationNumber() in Vehicle
overridden method is final
```

This happens because Java does not allow a subclass to override a method declared as `final` in its parent class.

The `final` keyword protects the method from being changed by subclasses, ensuring that all vehicle types use the original implementation provided by `Vehicle`.


### Question 3: Polymorphism (Staff Payroll)

**1. Compile-time Polymorphism**

Compile-time polymorphism is demonstrated through method overloading in the `Payroll` class. The `calculateBonus()` method has two versions:

- `calculateBonus(Employee e)` calculates a bonus of 10% of the employee's pay.
- `calculateBonus(Employee e, double percent)` calculates a bonus using a percentage supplied by the user.

Java determines which method to call based on the number and types of arguments provided.

**2. Run-time Polymorphism**

Run-time polymorphism is demonstrated through method overriding in the `Employee` subclasses.

- `HourlyEmployee` overrides `calculatePay()` and `getRole()`.
- `CommissionEmployee` overrides `calculatePay()` and `getRole()`.
- `Intern` overrides `getRole()`.

Each subclass provides its own implementation of the inherited methods.

**3. Why Each Employee Prints the Correct Role**

All employee objects are stored in an `Employee[]` array, even though they belong to different subclasses.

For example:

```java
Employee[] staff = {
    new Employee("Michael", "ST001", 4000.0),
    new HourlyEmployee("Kojo", "ST002", 20.0, 180),
    new CommissionEmployee("Ama", "ST003", 3000.0, 10000.0, 0.05),
    new Intern("Abena", "ST004")
};
```

Although the array has the type `Employee[]`, each element refers to an actual object of its respective class.

When `toString()` calls `getRole()` and `calculatePay()`, Java uses the overridden methods belonging to the actual object at runtime. This is called dynamic method dispatch.

Therefore, each employee displays the correct role and pay, even though all the objects are stored in an `Employee[]` array.


### Question 4: Abstraction 

#### 1. Testing the Abstract Class

I attempted to create an object directly from the `Notification` abstract class using:

```java
Notification notification = new Notification("0241234567", "Hello students");
```

**Compiler Error:**

```text
Notification is abstract; cannot be instantiated
```

**Explanation:**

The error occurs because `Notification` is an abstract class. Abstract classes cannot be instantiated directly. They are designed to serve as parent classes for other classes.

In this assignment, `SmsNotification`, `EmailNotification` and `PushNotification` extend the `Notification` class and provide implementations for its abstract methods.

#### 2. Why Notification Is an Abstract Class

`Notification` is an abstract class because it provides a common foundation for all notification types.

It contains shared private fields such as `recipient` and `message`, a constructor, getters and the `send()` method.

It also declares abstract methods such as `getChannel()`, `isValidRecipient()` and `getCost()`, which must be implemented by its subclasses.

#### 3. Why Schedulable Is an Interface

`Schedulable` is an interface because it defines a behaviour that different notification classes can implement.

Both `SmsNotification` and `EmailNotification` implement `Schedulable` because they support scheduling.

However, `PushNotification` does not implement the interface because it is not required to support scheduling.

#### 4. Difference Between an Abstract Class and an Interface

| Abstract Class | Interface |
|---|---|
| Can contain fields and constructors. | Cannot have ordinary instance fields or constructors. |
| Can contain abstract and implemented methods. | Defines a contract through methods. |
| A class inherits using `extends`. | A class uses `implements`. |
| A class can extend only one class. | A class can implement multiple interfaces. |