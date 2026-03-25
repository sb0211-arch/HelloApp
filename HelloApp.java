public class HelloApp {
    public static void main(String[] args) {

        // If no arguments, print default message
        if (args.length == 0) {
            System.out.println("Hello, World!");
            return;
        }

        String result = "";

        // Enhanced for loop to process multiple names
        for (String name : args) {
            result += name + ", ";
        }

        // Remove trailing ", " using substring
        result = result.substring(0, result.length() - 2);

        // Final output
        System.out.println("Hello, " + result + "!");
    }
}