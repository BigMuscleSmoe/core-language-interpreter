public class Op {
    private int kind; // 1=int, 2=id, 3=(exp)
    private int intVal;
    private Id id;
    private Exp exp;

    // <op> ::= <int> | <id> | (<exp>)
    public void parse() {
        Core t = Parser.currentToken();
        if (t == Core.INTCONST) {
            kind = 1;
            intVal = Parser.intVal();
            Parser.skipToken();
        } else if (t == Core.ID) {
            kind = 2;
            String name = Parser.idName();
            id = Id.get(name);
            Parser.skipToken();
        } else if (t == Core.LPAREN) {
            kind = 3;
            Parser.expect(Core.LPAREN);
            exp = new Exp();
            exp.parse();
            Parser.expect(Core.RPAREN);
        } else {
            System.err.println("Parse error in <op>, unexpected token: " + t);
            System.exit(1);
        }
    }

    public void print() {
        switch (kind) {
            case 1:
                System.out.print(intVal);
                break;
            case 2:
                System.out.print(id.getName());
                break;
            case 3:
                System.out.print("(");
                exp.print();
                System.out.print(")");
                break;
        }
    }

    public int eval() {
        switch (kind) {
            case 1: return intVal;
            case 2: return id.getValue();
            case 3: return exp.eval();
        }
        return 0;
    }
}
