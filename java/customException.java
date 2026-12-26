class InvalidAgeException extends Exception {
    InvalidAgeException(String message) {
        super(message);
    }
}

class CustomException {
    public static void main(String[] args) {
        try {
            int age = 15;

            if (age < 18) {
                throw new InvalidAgeException("Age is below 18");
            }

            System.out.println("Valid age");
        } catch (InvalidAgeException e) {
            System.out.println(e.getMessage());
        }
    }
}