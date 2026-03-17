public class HelloApp {
    public static void main(String[] args) {
        String name;

        // Check if a command-line argument is provided
        if (args.length > 0) {
            // Use the first argument as the name
            name = args[0];
        } else {
            // Default to "World" if no argument is given
            name = "World";
        }

        // Display the personalized greeting
        System.out.println("Hello, " + name + "!");
    }
}