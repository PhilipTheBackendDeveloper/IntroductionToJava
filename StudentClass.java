class Student {
    private int id;
    private String name;

    public Student(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

}

public class StudentClass {
    public static void main(String[] args) {
        Student s1 = new Student(9303, "Philip");
        System.out.println(s1.getId() + " " + s1.getName());

        Student s2 = new Student(9304, "Henorkam");
        System.out.println(s2.getId() + " " + s2.getName());

        Student s3 = new Student(9305, "Ezekiel");
        System.out.println(s3.getId() + " " + s3.getName());

        Student s4 = new Student(9306, "Owuraku");
        System.out.println(s4.getId() + " " + s4.getName());

    }
}
