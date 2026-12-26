interface Greeting {
    void sayHello();
}

class LambdaDemo {
    public static void main(String[] args) {

        Greeting g = () -> {
            System.out.println("Hello Java");
        };

        g.sayHello();
    }
}