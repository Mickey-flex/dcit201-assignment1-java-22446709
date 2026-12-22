### Question 1: Encapsulation

**Why does `MoMoWallet` have no `setBalance()` method?**

The class does not have a `setBalance()` method because the balance should only change through controlled operations such as `deposit()`, `withdraw()`, and `transfer()`. This protects the wallet from unauthorized or invalid changes to its balance.

**Why does `MoMoWallet` have no `getPin()` method?**

The class does not have a `getPin()` method because the PIN is confidential information. Making it accessible could expose the user's security credentials and allow unauthorized people to access the wallet.

**What could go wrong if `balance` were public?**

If `balance` were public, other classes could directly change its value without following the wallet's rules. For example, someone could set the balance to a negative amount, increase it without making a deposit, or bypass withdrawal limits. Keeping it private protects the integrity of the wallet.