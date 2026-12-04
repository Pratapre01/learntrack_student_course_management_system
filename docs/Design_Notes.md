# Design Notes

## Why ArrayList and not an array

I don't know up front how many students, courses or enrollments there will be. An array has a fixed size, so I would have to create a bigger one and copy everything over whenever it fills up. ArrayList grows by itself and has `add`, `remove` and `size`, which is what the services needed. Looping with a for-each works the same on both, so nothing was lost.

## Where I used static and why

All of it is in `IdGenerator`. It has counters like `studentIdCounter` and methods like `getNextStudentId()`, all static. The ids have to be unique across the whole app, so there should be only one counter shared by everybody, not one per object. Because the methods are static, any service can call `IdGenerator.getNextStudentId()` without creating an object. The constructor is private so nobody makes an instance by mistake.

`InputValidator` is also static, since its methods only take a value and return true or false and don't need any state.

## Where I used inheritance

`Person` holds `id`, `firstName`, `lastName` and `email`. `Student` and `Trainer` both extend it and add their own fields (`batch` for student, `specialization` for trainer). Their constructors call `super(...)` to set the common fields.

`getDisplayName()` is written in `Person` and overridden in `Student` and `Trainer`. A student shows its batch next to the name and a trainer shows the specialization.

What I got from this: the common fields are written only once, and a Student is clearly a kind of Person. The overriding is also a small example of polymorphism, because calling `getDisplayName()` on a `Person` variable gives the version of the actual object.

## Code structure

- `entity` only has data and getters/setters
- `service` has the logic (add, find, update, duplicate checks)
- `Main` (in the base package) reads input, prints menus and calls services
- `exception` has my two custom exceptions
- `util` has the id generator and the validator

Keeping `Main` free of logic made it easier to fix bugs, because I always knew whether a problem was in the menu or in the service.
