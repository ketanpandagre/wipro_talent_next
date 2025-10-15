import java.util.Optional;

// 1. Avoid NullPointerException with Optional
public class Solutions {
    public static void main(String[] args) {
        //Q1)
        String[] names = new String[5];
        Optional<String> firstName = Optional.ofNullable(names[0]);
        firstName.ifPresent(name -> System.out.print(name.length()));

        //Q2)
        String address = null;
        String output = Optional.ofNullable(address).orElse("India");
        System.out.println(output);

    }
    //Q3)Throw custom exception if Employee is null
    class Employee {
        // employee fields
    }

    class InvalidEmployeeException extends RuntimeException {
        public InvalidEmployeeException(String message) {
            super(message);
        }
    }

    public class OptionalAssignment3 {
        public static void main(String[] args) {
            Employee emp = null;
            Employee validEmp = Optional.ofNullable(emp)
                    .orElseThrow(() -> new InvalidEmployeeException("Employee is invalid"));
            System.out.println("Employee object is valid");
        }
    }

}


