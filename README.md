# Exercise 1: Design Patterns in Java

Welcome! 🎉

This project is all about **design patterns in Java**—those handy solutions that experienced developers use to solve common problems in software design. In this exercise, you’ll find simple, easy-to-follow examples of **Creational, Structural, and Behavioral** patterns. Each example is self-contained, so you can pick one, run it, and see it in action immediately.

Think of this as your playground for learning how design patterns work in real life.

---

## How to Try It Out 💻

Running these demos is super simple. Just open your terminal, navigate to the folder with the Java files, and run:

```bash
# Compile the Java file
javac [FileName].java

# Run it
java [FileName]
```

**For example, to try the Singleton demo:**

```bash
javac Creational1_SingletonDemo.java
java Creational1_SingletonDemo
```

And you’re good to go! 🚀

---

## Creational Patterns – How Objects are Born 🍼

These patterns help with **creating objects** in smart ways—making your code more flexible and reusable.

### Singleton

* **File:** `Creational1_SingletonDemo.java`
* **What it does:** Makes sure a class **only has one instance** and gives you a **global access point** to it.
* **Why it’s useful:** Perfect for something like a **database connection** that you don’t want duplicated.

### Factory

* **File:** `Creational2_FactoryDemo.java`
* **What it does:** Lets you **create objects without specifying their exact class**.
* **Example:** A `TransportFactory` that can create a `Truck` or a `Ship` without the client code worrying about the details.

---

## Structural Patterns – Building Blocks of Code 🏗️

These patterns show you how to **assemble classes and objects** into bigger systems without making things messy.

### Adapter

* **File:** `Structural1_AdapterDemo.java`
* **What it does:** Lets objects with **incompatible interfaces** work together.
* **Example:** A `PrinterAdapter` lets a new system use an old `LegacyPrinter`.

### Decorator

* **File:** `Structural2_DecoratorDemo.java`
* **What it does:** Adds **extra behavior** to objects on the fly.
* **Example:** Add `Milk` and `Sugar` to a `BasicCoffee` without touching the original code. ☕

---

## Behavioral Patterns – How Objects Talk to Each Other 🗣️

These patterns focus on **interactions and responsibilities** between objects.

### Strategy

* **File:** `Behavioral1_StrategyDemo.java`
* **What it does:** Lets you **swap algorithms at runtime**.
* **Example:** An `Order` can use `CardPayment` or `WalletPayment` without changing the `Order` class itself.

### Observer

* **File:** `Behavioral2_ObserverDemo.java`
* **What it does:** Creates a **one-to-many relationship**, where one object notifies all the others when something changes.
* **Example:** A `NewsAgency` notifies all its `Users` when a new story is published. 📰

---

## Why You’ll Love This Project ❤️

* **Hands-on examples:** See each pattern in action.
* **Easy to follow:** Simple Java files, easy to compile and run.
* **Learn by doing:** Perfect for beginners who want to understand **why patterns matter**.

---

## Quick Start 🚀

1. Grab the code (clone the repo or download).
2. Pick a demo you’re curious about.
3. Compile it with `javac` and run it.
4. Watch the magic of design patterns in action! ✨

---

## References 📚

* *Design Patterns: Elements of Reusable Object-Oriented Software* by Erich Gamma et al.
* [Java Documentation](https://docs.oracle.com/javase/8/docs/)

---

Perfect! Since Exercise 2 contains **two separate projects** included as **Git submodules**, we can create a **concise, clear README section** for Exercise 2 that fits naturally at the end of your Exercise 1 README. Here’s a human-friendly version you can append:

---

## Exercise 2 – Additional Projects 🚀

This part of the repository contains **two separate projects**, both included as **Git submodules**. These are self-contained and demonstrate practical applications:

### 1️⃣ Astronaut Schedule Organizer

* **Folder:** `Exercise 2/Astronaut/`
* **Description:** A project that helps organize astronaut schedules efficiently.
* **Note:** This is a standalone project with its own files and structure.

### 2️⃣ Mars Rover

* **Folder:** `Exercise 2/Mars Rover/`
* **Description:** A project that simulates controlling a Mars Rover on a grid with obstacles and commands.
* **Note:** Fully functional as a separate module.



