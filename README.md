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