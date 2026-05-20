public class Main {
    public static void main(String[] args) {
        if (args.length != 2) {
            System.err.println("Usage: java Main <programfile> <datafile>");
            System.exit(1);
        }

        try {
            // 1) Create the scanner for the Core program
            CoreTokenizer.ScannerCore sc =
                    new CoreTokenizer.ScannerCore(args[0]);

            // 2) Give it to the Parser
            Parser.init(sc);

            // 3) Parse the program
            Prog prog = new Prog();
            prog.parse();

            // 4) Ensure we’re at EOF
            if (Parser.currentToken() != Core.EOF) {
                System.err.println("Error: extra tokens after end of program.");
                System.exit(1);
            }

            // 5) Set up data file
            DataEnv.dataReader = new DataReader(args[1]);

            // 6) Pretty-print then execute
            prog.print(0);
            prog.exec();

        } catch (Exception e) {
            System.err.println("Fatal error: " + e.getMessage());
            e.printStackTrace();
            System.exit(1);
        }
    }
}
