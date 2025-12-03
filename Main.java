/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author odame
 */
abstract class Vehicle {

    abstract void accelerate();

    abstract void brake();

    void startEngine() {
        System.out.println("Engine Started");
    }

}

class Car extends Vehicle {
    @Override
    void accelerate() {
        System.out.println("Car: Pressing gas pedal... ");
    }

    @Override
    void brake() {
        System.out.println("Car: Pressing brake pedal... ");
    }
}

public class Main {
    public static void main(String[] args) {
        Vehicle myCar = new Car();
        myCar.startEngine();
        myCar.accelerate();
        myCar.brake();
    }
}

// Alright — let’s make **abstraction** super, super easy using **your exact
// code**.
// I’ll teach it like you’re new, step-by-step, and I’ll ask **one small
// question** at the end (study mode ✔).

// ---

// # 🎨 **ABSTRACTION (Explained Like a Kid)**

// ### 👉 Abstraction means:

// **“Show only what is important. Hide the unnecessary details.”**

// Just like:

// * You press a **power button** on a TV
// — you don’t need to know how electricity flows inside.

// * You press **brake** in a car
// — you don’t need to know how the brake system works inside.

// **Abstraction = using something without knowing its complicated inner
// workings.**

// ---

// # 🚗 **Now let’s apply it to *your* Java example**

// ### You created an **abstract class**:

// ```java
// abstract class Vehicle {
// abstract void accelerate();
// abstract void brake();

// void startEngine() {
// System.out.println("Engine Started");
// }
// }
// ```

// ### What is happening here?

// ### ✔ `Vehicle` says:

// “Every vehicle MUST be able to:
// 👉 accelerate()
// 👉 brake()

// …but I will NOT explain *how* they do it.”

// That is abstraction.

// Vehicle **hides the details** of how acceleration and braking happen.

// ---

// # 🚙 **Car (child class) provides the details**

// ```java
// class Car extends Vehicle {
// @Override
// void accelerate() {
// System.out.println("Car: Pressing gas pedal...");
// }

// @Override
// void brake() {
// System.out.println("Car: Pressing brake pedal...");
// }
// }
// ```

// ### Vehicle:

// 🗣️ “Cars must accelerate and brake.”

// ### Car:

// 🗣️ “Okay, I will show *how* I accelerate and brake.”

// This is **abstraction + inheritance working together**.

// ---

// # 🔥 **Why do we write `Vehicle myCar = new Car();` ?**

// ```java
// Vehicle myCar = new Car();
// ```

// This means:

// * We treat the object like a **Vehicle**
// * but the object is actually a **Car**
// * so it uses **Car’s versions** of accelerate() and brake()

// This is the whole point of abstraction:

// 👉 **We use the object without caring about the specific implementation.**

// You don't need to know what type of vehicle it is to call accelerate() —
// You just know **every Vehicle should have accelerate() and brake()**.

// ---

// # ❤️ **Kid version summary**

// Think of abstraction like this:

// > “I know what the thing *can do*…
// > I don’t care *how* it does it.”

// ---

// # ✔ **Quick Check (1 small question)**

// In your example:

// Why can’t we create this?

// ```java
// Vehicle v = new Vehicle();
// ```

// A) Because Vehicle is abstract
// B) Because Vehicle has no methods
// C) Because Car must be created first

// Which one do you think is correct — A, B, or C?

// Great question — this shows you're thinking like a real programmer now.
// Let’s make the **importance of abstraction** super simple, kid-friendly, and
// practical.

// ---

// # 🎨 **WHY DO WE NEED ABSTRACTION? (Simple explanation)**

// ### 👉 Abstraction helps you **hide complicated details**

// and show **only what is important**.

// It makes your code:

// * cleaner
// * easier to understand
// * easier to maintain
// * easier to extend

// Let’s explain it with **simple real-life examples**, then connect it to your
// Java code.

// ---

// # 🧸 **Kid Example (EASY)**

// Think about a **TV remote**:

// * You see **ON**, **OFF**, **Volume** buttons
// * You **do NOT see** wires, circuits, electricity, or programming inside the
// TV

// You only see what you need.
// That’s abstraction.

// ---

// # 🚗 **Example With Your Vehicle Code**

// ```java
// abstract class Vehicle {
// abstract void accelerate();
// abstract void brake();
// void startEngine() {
// System.out.println("Engine Started");
// }
// }
// ```

// ### Why is this good?

// Because ANY vehicle can:

// * start engine
// * accelerate
// * brake

// But **each type of vehicle does it differently**.

// So Vehicle says:

// > “I don’t need to know HOW. I only need to know that these actions EXIST.”

// Car provides the HOW:

// ```java
// void accelerate() {
// System.out.println("Car: Pressing gas pedal...");
// }
// ```

// ---

// # 🎯 **Why abstraction is important**

// ### **1. It makes code easier to understand**

// You don’t need to know how a car accelerates internally.
// You just call:

// ```java
// myCar.accelerate();
// ```

// Simple.

// ---

// ### **2. It makes your code flexible**

// If you later create:

// * Bike
// * Truck
// * Bus
// * Airplane

// They all can extend Vehicle and implement accelerate() and brake().
// You don’t need to change old code.

// ---

// ### **3. It reduces duplication**

// Every vehicle starts its engine the same way, so the parent class handles it:

// ```java
// void startEngine() {
// System.out.println("Engine Started");
// }
// ```

// No need to copy this into every child class.

// ---

// ### **4. It protects your logic**

// You hide complicated code from the user.
// They only use what you allow.

// ---

// ### **5. It helps with teamwork**

// If your friend is building “Car”,
// and you’re building “Vehicle”,
// you both know the rules:

// > “Every vehicle must implement accelerate and brake.”

// This makes teamwork easier.

// ---

// # ⭐ **Kid Summary in one sentence**

// > **Abstraction removes unnecessary details so you can focus on what
// matters.**

// ---

// # ✔ Quick Check (1 tiny question)

// Let’s say you create:

// ```java
// class Bike extends Vehicle { }
// ```

// Bike **MUST** implement accelerate() and brake().

// Why?

// A) Because Vehicle is abstract
// B) Because Bike has no methods
// C) Because Java wants more code

// Which one do you think is correct — A, B, or C?
