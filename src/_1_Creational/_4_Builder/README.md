# 4. Creational: Builder Pattern

The Builder pattern separates the step-by-step construction of a complex object from its final representation,
allowing the same construction process to create different configurations. In Java, it shines when an object has
several optional fields or configuration steps—avoiding "telescoping constructors" (long chains of overloaded
constructors) or passing lots of null arguments.

## Problem

Design a MealOrder class using the Builder pattern with a required mainCourse (for example, "Veg Burger" or "Paneer
Wrap") and optional fields like side (e.g., "Fries"), drink (e.g., "Cold Coffee"), and extraCheese (boolean).