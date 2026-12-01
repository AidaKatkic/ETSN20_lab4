import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class Search {

    public static void main(String[] args) {
        boolean ignoreCase = false;
        String pattern;
        String fileName;

        if (args.length == 2) {
            pattern = args[0];
            fileName = args[1];
        } else if (args.length == 3 && args[0].equals("-i")) {
            ignoreCase = true;
            pattern = args[1];
            fileName = args[2];
        } else {
            System.out.println("Usage: search [-i] <pattern> <file>");
            return;
        }

        searchFile(pattern, fileName, ignoreCase);
    }

    public static void searchFile(String pattern, String fileName,
                                  boolean ignoreCase) {

        try (BufferedReader reader = new BufferedReader(
                new FileReader(fileName))) {

            String line;

            while ((line = reader.readLine()) != null) {
                if (ignoreCase) {
                    if (line.toLowerCase().contains(pattern.toLowerCase())) {
                        System.out.println(line);
                    }
                } else {
                    if (line.contains(pattern)) {
                        System.out.println(line);
                    }
                }
            }

        } catch (IOException e) {
            System.err.println("Error reading file: " + fileName
                    + " - " + e.getMessage());
        }
    }
}
