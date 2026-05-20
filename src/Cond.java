public class Cond {
    private int kind; // 1=comp, 2=!cond, 3=[cond && cond], 4=[cond || cond]
    private Comp comp;
    private Cond left;
    private Cond right;

    // <cond> ::= <comp> | !<cond> | [<cond> && <cond>] | [<cond> || <cond>]
    public void parse() {
        Core t = Parser.currentToken();
        if (t == Core.NOT) {
            kind = 2;
            Parser.expect(Core.NOT);
            left = new Cond();
            left.parse();
        } else if (t == Core.LBRACKET) {
            Parser.expect(Core.LBRACKET);
            left = new Cond();
            left.parse();
            Core op = Parser.currentToken();
            if (op == Core.AND) {
                kind = 3;
                Parser.expect(Core.AND);
            } else if (op == Core.OR) {
                kind = 4;
                Parser.expect(Core.OR);
            } else {
                System.err.println("Parse error in <cond>, expected && or ||");
                System.exit(1);
            }
            right = new Cond();
            right.parse();
            Parser.expect(Core.RBRACKET);
        } else {
            kind = 1;
            comp = new Comp();
            comp.parse();
        }
    }

    public void print() {
        switch (kind) {
            case 1:
                comp.print();
                break;
            case 2:
                System.out.print("!");
                left.print();
                break;
            case 3:
                System.out.print("[");
                left.print();
                System.out.print(" && ");
                right.print();
                System.out.print("]");
                break;
            case 4:
                System.out.print("[");
                left.print();
                System.out.print(" || ");
                right.print();
                System.out.print("]");
                break;
        }
    }

    public boolean eval() {
        switch (kind) {
            case 1: return comp.eval();
            case 2: return !left.eval();
            case 3: return left.eval() && right.eval();
            case 4: return left.eval() || right.eval();
        }
        return false;
    }
}
