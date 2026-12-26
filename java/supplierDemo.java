import java.util.function.Supplier;

class SupplierDemo {
    public static void main(String[] args) {

        Supplier<String> message = () -> "Welcome to Java";

        System.out.println(message.get());
    }
}