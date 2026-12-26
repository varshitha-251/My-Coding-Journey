class Student {
    int id;
    String name;

    Student() {
        id = 101;
        name = "Varshitha";
    }

    Student(int i, String n) {
        id = i;
        name = n;
    }

    void display() {
        System.out.println(id + " " + name);
    }
}

class ConstructorDemo {
    public static void main(String[] args) {
        Student s1 = new Student();
        Student s2 = new Student(102, "Rahul");

        s1.display();
        s2.display();
    }
}