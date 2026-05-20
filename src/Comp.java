public class Comp {
    private Op left;
    private Op right;
    private Core op; // NEQ, EQ, LT, GT, LTE, GTE

    // <comp> ::= (<op> <comp op> <op>)
    public void parse() {
        Parser.expect(Core.LPAREN);
        left = new Op();
        left.parse();

        Core t = Parser.currentToken();
        switch (t) {
            case NEQ:
            case EQ:
            case LT:
            case GT:
            case LTE:
            case GTE:
                op = t;
                Parser.skipToken();
                break;
            default:
                System.err.println("Parse error: invalid comparison operator: " + t);
                System.exit(1);
        }

        right = new Op();
        right.parse();
        Parser.expect(Core.RPAREN);
    }

    public void print() {
        System.out.print("(");
        left.print();
        System.out.print(" ");
        switch (op) {
            case NEQ: System.out.print("!="); break;
            case EQ: System.out.print("=="); break;
            case LT: System.out.print("<"); break;
            case GT: System.out.print(">"); break;
            case LTE: System.out.print("<="); break;
            case GTE: System.out.print(">="); break;
        }
        System.out.print(" ");
        right.print();
        System.out.print(")");
    }

    public boolean eval() {
        int a = left.eval();
        int b = right.eval();
        switch (op) {
            case NEQ: return a != b;
            case EQ:  return a == b;
            case LT:  return a < b;
            case GT:  return a > b;
            case LTE: return a <= b;
            case GTE: return a >= b;
        }
        return false;
    }
}
