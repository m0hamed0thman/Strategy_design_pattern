# Strategy Design Pattern

## Overview

**Strategy** is a behavioral design pattern that lets you define a family of algorithms, put each one in its own class, and make them interchangeable at runtime. The client that uses an algorithm doesn't need to know which specific implementation is running behind it.

## The Problem

Applications often need more than one way to perform the same task. A common example: an e-commerce checkout that supports payment by credit card, PayPal, or cash on delivery.

Each method is implemented completely differently, but all of them belong to the same family: a payment operation.

A naive implementation handles this with a large if/else or switch-case block that picks the right logic based on some flag. Every time a new payment method is added, that same block has to be edited — which violates the **Open/Closed Principle** (open for extension, closed for modification).

## The Solution

Extract each algorithm (each payment method) into its own class, and have all of them implement one shared interface.

A **Context** class holds a reference to the current strategy and delegates execution to it. Client code only ever talks to the Context — never to a concrete strategy directly. This is what makes the strategy swappable at runtime without touching client code.

## Structure

| Component | Role |
|---|---|
| `Client` | Code that uses the behavior (e.g. the checkout page) |
| `Context` | Holds a reference to the current strategy and delegates execution to it (e.g. `PaymentContext`) |
| `Strategy` (interface) | The shared contract every algorithm must implement |
| `ConcreteStrategy` | One class per algorithm/variant (e.g. `CreditCardPayment`, `PayPalPayment`, `CashPayment`) |

```
Client ──uses──▶ Context ──delegates to──▶ Strategy (interface)
                                                 ▲
                              ┌──────────────────┼──────────────────┐
                       CreditCardPayment    PayPalPayment       CashPayment
```

## When to Use It (Applicability)

- You have several classes that do the same job, differing only in *how* they do it.
- You need to switch between algorithms at runtime, not just at compile time.
- You want to eliminate a large conditional block that selects behavior.
- You keep editing the same class every time you add a new variant, instead of adding new code alongside it.

## Implementation Steps

1. Define a base interface (contract) that any algorithm/strategy must comply with.
2. Implement each algorithm as its own class conforming to that interface.
3. Create a `Context` class that holds a reference to the active strategy, with a method (e.g. `setStrategy()`) to swap it at runtime.
4. Have client code interact only with the `Context` — it should never need to know which concrete strategy is active.


## Pros

- Follows the Open/Closed Principle: new algorithms can be added without modifying existing code.
- Removes long if/else or switch-case chains.
- Encapsulates each algorithm's implementation details away from the code that uses it.
- Allows behavior to be swapped at runtime.
- Favors composition over deep inheritance hierarchies.

## Cons

- Increases the number of classes in the codebase, even for minor variations.
- The client must be aware of the available strategies to choose the right one.
- Can be overkill when there are only one or two algorithms that rarely change.
- In languages with first-class functions, a plain function can sometimes replace an entire strategy class.

## Strategy vs. State

Strategy and the State pattern share the exact same structure (Context + Interface + Concrete classes), but differ in intent:

- **Strategy**: the client explicitly chooses the algorithm (e.g. the user selects card or cash).
- **State**: the object changes its own behavior automatically based on internal logic (e.g. an order moves from `Pending` → `Shipped` → `Delivered`).

Confusing the two is a common mistake — structurally identical, semantically different.