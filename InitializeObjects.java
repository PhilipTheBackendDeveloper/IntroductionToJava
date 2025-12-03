public class InitializeObjects {
    static String name;
    static double price;

    static void set(String n, double p) {
        name = n;
        price = p;

    }

    static void get() {
        System.out.println("The Software name is: " + name + " and the price is: $" + price);
    }

    public static void main(String[] args) {
        InitializeObjects.set("Bora Capital Advisor Mobile App", 1000000000f);
        InitializeObjects.get();
    }
}
