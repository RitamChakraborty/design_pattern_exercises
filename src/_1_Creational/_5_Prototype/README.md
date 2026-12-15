# 5. Creational: Prototype Pattern

The Prototype pattern creates new objects by copying an existing object (the prototype) rather than instantiating from
scratch. 🧬 It is useful when creating a new object is costly or complex, or when you want variations of a configured
object without repeating setup code.

- 📋 Clone instead of rebuild: Start with a pre-configured instance and make copies, then customize only what differs.
- 🪞 Shallow vs. deep copy: Copying references shares nested mutable objects between the original and clone, whereas a
  deep copy duplicates nested state so changes stay isolated.

## Problem

Create a DocumentTemplate prototype (with fields like title, content, and a mutable list such as tags) and a cloning
method (clone() or copy()) so you can clone a base template and modify the copy without altering the original.