import java.io.*; // file reading stuff
import java.util.*; // Hashmaps

public class CoreTokenizer {

    /*
     *  Main Driver Method
     */
    public static void main(String[] args) {
        // check if the input file name given or not
        if (args.length != 1) {
            System.err.println("Usage: java CoreTokenizer <inputfile>");
            //exits
            System.exit(1);
        }
        try {
            // create scannercore object to handle tokenizing
            ScannerCore sc = new ScannerCore(args[0]);
            //keep scanning until EOF (33) or error (34)
            while (true) {
                // get the current token type code (number 1-34) 
                int t = sc.getToken();
                System.out.println(t); 

                // Token 33 = EOF (end of file)
                // Token 34 = ERROR (invalid token)
                if (t == 33 || t == 34) break; 
                sc.skipToken(); // move to next token
            }
        } catch (IOException ioe) {
            // failed file reading, prints errors and exits
            System.err.println("I/O error: " + ioe.getMessage());
            System.exit(1);
        }
    }

    /*
     * Inner class that does the Tokenizing
     */
    static final class ScannerCore {
        // buffer reader reads the inpt file line
        private final BufferedReader br;

        // Token tables
        private static final Map<String,Integer> RESERVED = new HashMap<>();
        private static final Map<String,Integer> SPECIAL  = new HashMap<>();

        //static bocks: runs once, when the class is load
        static {
            // Reserved words   
            RESERVED.put("program", 1);
            RESERVED.put("begin",   2);
            RESERVED.put("end",     3);
            RESERVED.put("int",     4);
            RESERVED.put("if",      5);
            RESERVED.put("then",    6);
            RESERVED.put("else",    7);
            RESERVED.put("while",   8);
            RESERVED.put("loop",    9);
            RESERVED.put("read",   10);
            RESERVED.put("write",  11);

            // Special symbols
            SPECIAL.put(";", 12);
            SPECIAL.put(",", 13);
            SPECIAL.put("=", 14);
            SPECIAL.put("!", 15);
            SPECIAL.put("[", 16);
            SPECIAL.put("]", 17);
            SPECIAL.put("&&",18);
            SPECIAL.put("||",19);
            SPECIAL.put("(", 20);
            SPECIAL.put(")", 21);
            SPECIAL.put("+", 22);
            SPECIAL.put("-", 23);
            SPECIAL.put("*", 24);
            SPECIAL.put("!=",25);
            SPECIAL.put("==",26);
            SPECIAL.put("<", 27);
            SPECIAL.put(">", 28);
            SPECIAL.put("<=",29);
            SPECIAL.put(">=",30);
        }

        // all the tokens from the current line of input
        private final List<Token> currentLineTokens = new ArrayList<>();
        // points to which token we are at right now
        private int cursor = 0;

        //keeps track of the current token being examined 
        private Token currentToken = null;
        // turn True once EOF
        private boolean eofReached = false;

        // Each token has a code (the numeric type) and a string version (its text)
        private static final class Token {
            final int code;      // token number (1–34)
            final String lexeme; // actual text, like “123” or “X1” (only needed for 31=int, 32=id)
            Token(int c, String lx) { code = c; lexeme = lx; }
        }

        /*
         *  Constructor 
         *  Opens the input file and immediately reads the first line of tokens
         */

        public ScannerCore(String filename) throws IOException {
            this.br = new BufferedReader(new FileReader(filename));
            tokenizeLine(); // prime first line (may set EOF if file is empty)
        }

        /*
         * getToken() looks at the current token and return its code (1-34)
         * Does not move the cursor forward 
         * 
         */
        public int getToken() {
            // If we already know the current token, return its code
            if (currentToken != null) return currentToken.code;
            // file has already ended, return 33
            if (eofReached) {
                currentToken = new Token(33, null);
                return 33;
            }
            // we have reached the end of the current line's of tokens, read the next line
            if (cursor >= currentLineTokens.size()) {
                try {
                    tokenizeLine();
                } catch (IOException e) {
                    // If there’s a read error, treat it as EOF
                    eofReached = true;
                    currentToken = new Token(33, null);
                    return 33;
                }
            }
            // If the new line hit EOF, return that
            if (eofReached) {
                currentToken = new Token(33, null);
                return 33;
            }
            //Safety net: somehow there are no tokens,treat as EOF
            if (currentLineTokens.isEmpty()) {
                currentToken = new Token(33, null);
                eofReached = true;
                return 33;
            }
             // Grab the current token (without advancing) and return its code.
            currentToken = currentLineTokens.get(cursor);
            return currentToken.code;
        }

        /*
         * skiptoken() moves the cursor to the next token. 
         * unless EOF or Error
         */
        public void skipToken() throws IOException {
            int t = getToken(); // current token
            if (t == 33 || t == 34) return; // do not move past EOF or error
            // moves to next token in the current line
            cursor++;
            currentToken = null; // reset the old token (clear)

            // we stepped past the end of the token on this line, read the next line
            if (cursor >= currentLineTokens.size()) {
                tokenizeLine();
            }
        }

        /*
         * intVal() only valid if the current token is an INT (31)
         * Returns the integer value of the token
         */
        public int intVal() {
            int t = getToken();
            // Error handling, not a number
            if (t != 31) {
                System.err.println("intVal() called when current token not INT (31).");
                System.exit(1);
            }
            try {
                return Integer.parseInt(currentToken.lexeme); // convert text to int
            } catch (NumberFormatException nfe) {
                // error handling 
                System.err.println("Invalid integer lexeme: " + currentToken.lexeme);
                System.exit(1);
                return 0; // need this return to meet Java requirment, not reachable 
            }
        }

        /*
         * idName() only valid if the current is an ID
         * Returns the indentifier (X, JIMMY22)
         */
        public String idName() {
            int t = getToken();
            //Error handling, not identifier
            if (t != 32) {
                System.err.println("idName() called when current token not ID (32).");
                System.exit(1);
            }
            return currentToken.lexeme;
        }

        /*
         * Read the next non-empty/whitespace-only line from the file
         * and split it into tokens. Uses a "greedy" strategy for 2-char operators (e.g., "==", "<=").
         * If it finds an illegal token, it appends an ERROR token (34) and stops tokenizing this line.
         * If we hit EOF while trying to read a line, set eofReached.
         */
        private void tokenizeLine() throws IOException {
            // Reset line state
            currentLineTokens.clear();
            cursor = 0;
            currentToken = null;

            // done reading the file
            if (eofReached) return;

            // 1) Read lines until we find a non-empty one or hit EOF.
            String line;
            while (true) {
                line = br.readLine();
                if (line == null) { // nothing left to read
                    eofReached = true;
                    return;
                }
                if (!isAllWhitespace(line)) break; // skip empty/whitespace-only lines
            }

            // 2) Now go through the line character by character
            int i = 0;
            final int n = line.length();
            while (i < n) {
                char c = line.charAt(i);

                // Skip whitespace (spaces, tabs, CR)
                if (isWS(c)) { i++; continue; }

                // DIGIT => integer (read all the digits)
                if (isDigit(c)) {
                    int start = i;
                    i++;
                    while (i < n && isDigit(line.charAt(i))) i++;
                    String num = line.substring(start, i);
                    currentLineTokens.add(new Token(31, num));
                    continue;
                }

                /*
                 * lowercase, must be a reserved keyword 
                 * If not found in the reserved word list, it’s an error (code 34)
                 */
                if (isLower(c)) {
                    int start = i;
                    i++;
                    while (i < n && isLower(line.charAt(i))) i++;
                    String word = line.substring(start, i);
                    Integer code = RESERVED.get(word);
                    if (code != null) {
                        //valid stuff
                        currentLineTokens.add(new Token(code, word));
                    } else {
                        // any lowercase sequence that isn't a reserved word is illegal
                        currentLineTokens.add(new Token(34, word));
                        return; // stop tokenizing this line after error
                    }
                    continue;
                }

                /*
                 * UPPERCASE => identifier (must be A..Z then [A..Z0..9]* ; any lowercase inside => error)
                 */
                if (isUpper(c)) {
                    int start = i;
                    i++;
                    boolean error = false;
                    while (i < n) {
                        char ch = line.charAt(i);
                        if (isUpper(ch) || isDigit(ch)) {
                            i++;
                        } else if (isLower(ch)) {
                            // lowercase encountered in ID => illegal token
                            error = true;
                            // consume rest of contiguous letters/digits to present full bad chunk
                            i++;
                            while (i < n) {
                                char ch2 = line.charAt(i);
                                if (Character.isLetterOrDigit(ch2)) i++; else break;
                            }
                            break;
                        } else {
                            break; // hit a non-letter/digit -> stop the ID 
                        }
                    }
                    String id = line.substring(start, i);
                    if (error) {
                        //Not valid
                        currentLineTokens.add(new Token(34, id));
                        return; // stop after illegal token
                    } else {
                        // Identifier valid
                        currentLineTokens.add(new Token(32, id));
                    }
                    continue;
                }

                // Special symbols (greedy 2-char first)
                // Candidates for 2-char: &&, ||, !=, ==, <=, >=
                if (isSpecialStart(c)) {
                    String two = (i + 1 < n) ? ("" + c + line.charAt(i + 1)) : null;
                    if (two != null && SPECIAL.containsKey(two)) {
                        currentLineTokens.add(new Token(SPECIAL.get(two), two));
                        i += 2;
                        continue;
                    }
                    // If no 2-char match, try 1-character symbol 
                    String one = "" + c;
                    Integer code = SPECIAL.get(one);
                    if (code != null) {
                        currentLineTokens.add(new Token(code, one));
                        i++;
                        continue;
                    }
                }

                // Anything else is illegal token
                currentLineTokens.add(new Token(34, String.valueOf(c)));
                return; // stop after illegal token
            }

            // If line had only whitespace, loop back for another line.
            if (currentLineTokens.isEmpty()) {
                tokenizeLine();
            }
        }

        /*
         * SMALL HELPER FUNCTION!!!!! 
         */


         /*
          * Check if the whole string is only spaces/tabs
          */
        private static boolean isAllWhitespace(String s) {
            for (int i = 0; i < s.length(); i++) if (!isWS(s.charAt(i))) return false;
            return true;
        }

        // Basic character checks for different types
        private static boolean isWS(char c) { return c == ' ' || c == '\t' || c == '\r'; }
        private static boolean isDigit(char c) { return c >= '0' && c <= '9'; }
        private static boolean isLower(char c) { return c >= 'a' && c <= 'z'; }
        private static boolean isUpper(char c) { return c >= 'A' && c <= 'Z'; }

        private static boolean isSpecialStart(char c) {
            // Any char that begins (possibly) a special symbol
            switch (c) {
                case ';': case ',': case '=': case '!':
                case '[': case ']':
                case '&': case '|':
                case '(': case ')':
                case '+': case '-': case '*':
                case '<': case '>':
                    return true;
                default: return false;
            }
        }
    }
}
