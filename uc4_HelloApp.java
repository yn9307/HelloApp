public class uc4_HelloApp {

    public static void main(String[] args) {

        // If no command-line arguments are provided
        if (args.length == 0) {
            System.out.println("Hello, World");
        } 
        else {
            // Use StringBuilder to join multiple names
            StringBuilder nameBuilder = new StringBuilder();

            for (int i = 0; i < args.length; i++) {
                nameBuilder.append(args[i]);

                if (i < args.length - 1) {
                    nameBuilder.append(", ");
                }
            }

            String names = nameBuilder.toString();

            System.out.println("Hello, " + names);
        }
    }
}