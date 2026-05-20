public class Assign {
    private Id id;
    private Exp exp;

    // <assign> ::= <id> = <exp>;
    public void parse() {
        String name = Parser.idName();
        id = Id.get(name);  // undeclared check
        Parser.skipToken();

        Parser.expect(Core.EQUAL);
        exp = new Exp();
        exp.parse();
        Parser.expect(Core.SEMICOLON);
    }

    public void print(int indent) {
        for (int i = 0; i < indent; i++) System.out.print("    ");
        System.out.print(id.getName() + " = ");
        exp.print();
        System.out.println(";");
    }

    public void exec() {
        int v = exp.eval();
        id.setValue(v);
    }
}

