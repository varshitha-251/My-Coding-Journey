class Student {
    int id = 101;
    String name = "Varshitha";

    void display() {
        System.out.println("Student ID: " + id);
        System.out.println("Student Name: " + name);
    }
}

class ClassObject {
    public static void main(String[] args) {
        Student s = new Student();
        s.display();
    }
}