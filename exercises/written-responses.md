# Written exercise responses

## Chapter 3, question 1 — From UML to Java

The solid generalization arrows make both account classes subclasses of
`Account`. The dashed arrow means `SavingsAccount` implements
`InterestBearing`. Each subclass constructor calls the superclass constructor
with a starting balance.

```java
abstract class Account {
  protected double balance;

  public Account(double balance) {
    this.balance = balance;
  }

  public void deposit(double amount) {
    // Implementation omitted for the declaration exercise.
  }

  public abstract boolean withdraw(double amount);
}

interface InterestBearing {
  void addInterest();
}

class ChequingAccount extends Account {
  private double overdraftLimit;

  public ChequingAccount(double balance) {
    super(balance);
  }

  @Override
  public boolean withdraw(double amount) {
    throw new UnsupportedOperationException();
  }
}

class SavingsAccount extends Account implements InterestBearing {
  private double rate;

  public SavingsAccount(double balance) {
    super(balance);
  }

  @Override
  public boolean withdraw(double amount) {
    throw new UnsupportedOperationException();
  }

  @Override
  public void addInterest() {
    // Implementation omitted for the declaration exercise.
  }
}
```

## Chapter 8, question 3 — Reserve a study room

- **Primary actor** — A student.
- **Preconditions** — The student is signed in and has selected a room, date,
  and time.
- **Trigger** — The student submits the reservation request.
- **Success outcome** — The selected room is reserved for the student at the
  selected time, and the system displays the reservation details.

### Main success scenario

1. The student submits the selected room and time for reservation.
2. The system checks that the room is still available for that time.
3. The system records one confirmed reservation for the student.
4. The system displays a confirmation with the room, date, and time.

### Extensions

- **At step 2 or 3, another request has reserved the slot.** The system tells
  the student the slot is unavailable and lets them choose another slot. The
  existing reservation stays in place.
- **At step 3, the booking service cannot save the reservation.** The system
  tells the student the reservation could not be saved and lets them retry. It
  creates no reservation.
