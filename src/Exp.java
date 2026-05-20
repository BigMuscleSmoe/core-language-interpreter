public class Exp {
    private Fac fac;
    private Exp rest;
    private Core op; // PLUS or MINUS

    // <exp> ::= <fac> | <fac> + <exp> | <fac> - <exp>
    public void parse() {
        fac = new Fac();
        fac.parse();
        Core t = Parser.currentToken();
        if (t == Core.PLUS || t == Core.MINUS) {
            op = t;
            Parser.skipToken();
            rest = new Exp();
            rest.parse();
        }
    }

    public void print() {
        fac.print();
        if (rest != null) {
            System.out.print(op == Core.PLUS ? " + " : " - ");
            rest.print();
        }
    }

    public int eval() {
        int v = fac.eval();
        if (rest != null) {
            int r = rest.eval();
            if (op == Core.PLUS) v += r;
            else v -= r;
        }
        return v;
    }
}

