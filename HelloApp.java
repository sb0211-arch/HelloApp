public class HelloApp {
    public static void main(String[] args) {
        if (args.length == 0) {
            // No arguments provided, display default message
            System.out.println("Hello, World!");
        } else {
            // Concatenate all names with a comma-space delimiter
            String greeting = "Hello, " + String.join(", ", args) + "!";
            System.out.println(greeting);
        }
    }
}