/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author odame
 */
class Employee {
    private int id;
    private String name;

    public void setId(int id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }
}

public class Encapsulation2 {
    public static void main(String[] args) {
        Employee emp = new Employee();

        emp.setId(32);
        emp.setName("Philip");

        System.out.println("Employee ID: " + emp.getId());
        System.out.println("Employee Name: " + emp.getName());
    }

}

// Great — let’s learn **Encapsulation** the easy way, using *your exact code*.
// I’ll explain it **kid-friendly**, step-by-step, and I’ll check your
// understanding with **one tiny question** at the end.

// ---

// # 🎁 **What Is Encapsulation? (Kid-level explanation)**

// ### 👉 Encapsulation means:

// **“Hide the data and control how it is accessed.”**

// Think of it like putting your important items in a **locker**.
// Only you have the key — people cannot directly touch what’s inside.

// In Java:

// * You **hide variables** using `private`.
// * You **control access** using `getters` and `setters`.

// This keeps your data **safe**.

// ---

// # 🛑 Why can't we access fields directly?

// Because if these were public:

// ```java
// public int id;
// public String name;
// ```

// Anyone could do crazy things like:

// ```java
// emp.id = -999;
// emp.name = null;
// ```

// This can break your program.

// ---

// # 🔐 Encapsulation FIXES THIS by:

// ### ✔ Making data **private**

// ### ✔ Giving controlled access using **methods**

// Your class does exactly that:

// ```java
// private int id;
// private String name;
// ```

// Now no one outside the class can touch them directly.

// ---

// # 🔍 **Now let’s explain your code in simple English**

// ## 🔒 1. Private fields (hidden data)

// ```java
// private int id;
// private String name;
// ```

// These two are **locked inside the Employee class**.

// No other class can do:

// ```java
// emp.id = 10; // ❌ not allowed
// ```

// Because they’re private.

// ---

// ## 🔑 2. Setter Methods (allow controlled changes)

// ```java
// public void setId(int id) {
// this.id = id;
// }

// public void setName(String name) {
// this.name = name;
// }
// ```

// These methods are like **controlled doors**.

// You allow people to change the data **only through these methods**.

// You could even add rules:

// ```java
// if (id > 0) {
// this.id = id;
// }
// ```

// This protects your data.

// ---

// ## 🔍 3. Getter Methods (allow reading the data)

// ```java
// public int getId() {
// return id;
// }

// public String getName() {
// return name;
// }
// ```

// These methods allow people to *see* the data,
// but **not change it directly**.

// ---

// ## 🚀 4. Using the encapsulated object

// ```java
// Employee emp = new Employee();

// emp.setId(101);
// emp.setName("Geek");

// System.out.println(emp.getId());
// System.out.println(emp.getName());
// ```

// You are interacting with the private data **safely**,
// through the controlled methods.

// ---

// # 🧱 **Syntax of Encapsulation (Easy Format)**

// ### ✔ Step 1: Make variables private

// ```
// private dataType variableName;
// ```

// ### ✔ Step 2: Create a public setter

// ```
// public void setVariableName(dataType value) {
// this.variableName = value;
// }
// ```

// ### ✔ Step 3: Create a public getter

// ```
// public dataType getVariableName() {
// return variableName;
// }
// ```

// ---

// # 🎨 **Kid-friendly summary**

// > **Encapsulation is like putting your data inside a safe.
// > Only specific keys (methods) can open it.**

// ---

// # ✔ Quick Check (1 small question)

// Why do we write:

// ```java
// private int id;
// ```

// instead of:

// ```java
// public int id;
// ```

// A) To hide data and protect it
// B) To make code shorter
// C) Because Java does not allow public variables

// Which one do you think is correct — A, B, or C?
