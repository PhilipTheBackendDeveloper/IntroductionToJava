class Student {
    public Student() {
    }
}

public class CreatingObjects {
    public static void main(String[] args) {
        try {
            Class<?> c = Class.forName("Student");
            Student s = (Student) c.getDeclaredConstructor().newInstance();
            System.out.println(s);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

// Alright — let’s make this **VERY SIMPLE**, like you’re learning it for the
// first time.
// We’ll use *your example*, but I’ll explain it slowly, step-by-step, and check
// your understanding at the end.

// ---

// # 🌟 **WAYS TO CREATE OBJECTS IN JAVA (Very Simple Version)**

// Normally, you create an object like this:

// ```java
// Student s = new Student();
// ```

// This is the **normal way**.

// But Java has **other ways** too.
// Your example shows a more advanced way called **Reflection**.

// Let’s break it down like a kid.

// ---

// # 🧒 **Simple Explanation of Your Example**

// Here is your code:

// ```java
// Class<?> c = Class.forName("Student");
// Student s = (Student) c.getDeclaredConstructor().newInstance();
// ```

// This looks scary — but let’s make it simple.

// ---

// # 🍎 **Think of it like this:**

// ### 👉 Normal way:

// You say the class name directly:

// ```
// new Student();
// ```

// ### 👉 Reflection way:

// You **write the class name as a string** (text),
// and Java finds the class for you:

// ```
// "Student"
// ```

// Java then:

// 1. Finds the class
// 2. Finds its constructor
// 3. Creates an object for you
// 4. Gives it to you

// ---

// # 🔍 **Step-by-Step (Very Easy)**

// ### ✔ Step 1: Load the class by its name

// ```java
// Class<?> c = Class.forName("Student");
// ```

// This means:

// > “Java, please find the class called Student.”

// ---

// ### ✔ Step 2: Get its constructor and create a new object

// ```java
// Student s = (Student) c.getDeclaredConstructor().newInstance();
// ```

// This means:

// > “Use the constructor to make a new Student object.”

// It’s **exactly like doing**

// ```java
// new Student();
// ```

// but using a more advanced way.

// ---

// ### ✔ Step 3: Print the object

// ```java
// System.out.println(s);
// ```

// It prints something like:

// ```
// Student@6d06d69c
// ```

// This means an object was created successfully.

// ---

// # 🎨 **SUPER SIMPLE SUMMARY**

// ### Normal object creation:

// ```java
// Student s = new Student();
// ```

// ### Reflection object creation:

// ```java
// Class<?> c = Class.forName("Student");
// Student s = (Student) c.getDeclaredConstructor().newInstance();
// ```

// 👉 Both ways **create a Student object**
// 👉 But reflection is used when:

// * You don’t know the class name at compile time
// * You want to load classes dynamically
// * You are making frameworks, libraries, tools, databases, etc.

// Normal Java beginners **don’t use reflection often** — it’s more advanced.

// ---

// # 🏁 **Why learn it then?**

// Because Java frameworks use this, for example:

// * Spring Boot
// * Hibernate
// * Android internals
// * JUnit
// * Serialization

// They all create objects **without using `new` directly**.

// This is how they do it.

// ---

// # ✔ Mini Check (1 question)

// In your example:

// ```java
// Class<?> c = Class.forName("Student");
// ```

// What is happening here?

// A) Java creates a new Student object
// B) Java loads the Student class by its name
// C) Java deletes the Student class

// Which do you think is correct — A, B, or C?
