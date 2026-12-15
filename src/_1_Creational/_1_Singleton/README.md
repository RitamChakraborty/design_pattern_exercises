# 1. Creational: Singleton Pattern

The Singleton pattern ensures a class has only one instance across the application and provides a global point of access
to it. In Java, you typically achieve this by making the constructor private, holding a single instance internally, and
exposing a public static method to retrieve it. A common pitfall in multithreaded Java code is creating two instances
when two threads call the getter at the same time.

## Problem

Write a thread-safe AppConfig class in Java using the Singleton pattern that stores a sample setting (such as
environment = "PROD") and provides a way to read it.