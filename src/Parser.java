import java.io.IOException;

public class Parser {

    // NOTE: use the nested class type CoreTokenizer.ScannerCore
    private static CoreTokenizer.ScannerCore scanner;

    // init is called from Main
    public static void init(CoreTokenizer.ScannerCore sc) {
        scanner = sc;
    }

    public static Core currentToken() {
        int code = scanner.getToken();          // from ScannerCore
        return Core.fromCode(code);
    }

    public static void expect(Core expected) {
        Core actual = currentToken();
        if (actual != expected) {
            System.err.println("Parse error: expected " + expected +
                               " but found " + actual);
            System.exit(1);
        }
        skipToken();
    }

    public static void skipToken() {
        try {
            scanner.skipToken();                // from ScannerCore
        } catch (IOException e) {
            System.err.println("I/O error in scanner: " + e.getMessage());
            System.exit(1);
        }
    }

    public static int intVal() {
        return scanner.intVal();
    }

    public static String idName() {
        return scanner.idName();
    }
}
