import java.util.function.Predicate;

class PredicateDemo {
    public static void main(String[] args) {

        Predicate<Integer> p = n -> n > 10;

        System.out.println(p.test(15));
        System.out.println(p.test(5));
    }
}