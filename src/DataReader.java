import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class DataReader {
    private BufferedReader br;

    public DataReader(String filename) throws IOException {
        br = new BufferedReader(new FileReader(filename));
    }

    public int nextInt() {
        String line;
        try {
            while (true) {
                line = br.readLine();
                if (line == null) {
                    System.err.println("Runtime error: no more data for read.");
                    System.exit(1);
                }
                line = line.trim();
                if (line.isEmpty()) continue;
                try {
                    return Integer.parseInt(line);
                } catch (NumberFormatException nfe) {
                    System.err.println("Invalid integer in data file: " + line);
                    System.exit(1);
                }
            }
        } catch (IOException e) {
            System.err.println("I/O error reading data file: " + e.getMessage());
            System.exit(1);
        }
        return 0; // unreachable
    }
}

