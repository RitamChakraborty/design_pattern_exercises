# 2. Creational: Factory Method Pattern

The Factory Method pattern defines an interface or abstract class for creating an object, while letting subclasses
decide which concrete class to instantiate. Instead of calling new directly across your business logic, client code
works with a common product type and delegates creation to a creator class or factory method.

## Problem

Design a notification system using the Factory Method pattern where a creator defines a factory method (such as
createNotification()) and concrete creators return specific Notification implementations (EmailNotification or
SmsNotification).