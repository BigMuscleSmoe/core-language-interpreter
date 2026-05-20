public class Fac {
    private Op op;
    private Fac rest;

    // <fac> ::= <op> | <op> * <fac>
    public void parse() {
        op = new Op();
        op.parse();
        if (Parser.currentToken() == Core.MULT) {
            Parser.expect(Core.MULT);
            rest = new Fac();
            rest.parse();
        }
    }

    public void print() {
        op.print();
        if (rest != null) {
            System.out.print(" * ");
            rest.print();
        }
    }

    public int eval() {
        int v = op.eval();
        if (rest != null) {
            v *= rest.eval();
        }
        return v;
    }
}
