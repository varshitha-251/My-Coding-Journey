class Student {
    private int age = 20;

    public void setAge(int a) {
        age = a;
    }

    public int getAge() {
        return age;
    }
}

class Encapsulation {
    public static void main(String[] args) {
        Student s = new Student();

        s.setAge(21);

        System.out.println("Age: " + s.getAge());
    }
}