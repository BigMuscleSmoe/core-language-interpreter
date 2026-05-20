public class If {
    private Cond cond;
    private StmtSeq thenPart;
    private StmtSeq elsePart; // may be null

    // <if> ::= if <cond> then <stmt seq> end;
    //        | if <cond> then <stmt seq> else <stmt seq> end;
    public void parse() {
        Parser.expect(Core.IF);
        cond = new Cond();
        cond.parse();
        Parser.expect(Core.THEN);
        thenPart = new StmtSeq();
        thenPart.parse();
        if (Parser.currentToken() == Core.ELSE) {
            Parser.expect(Core.ELSE);
            elsePart = new StmtSeq();
            elsePart.parse();
        }
        Parser.expect(Core.END);
        Parser.expect(Core.SEMICOLON);
    }

    public void print(int indent) {
        for (int i = 0; i < indent; i++) System.out.print("    ");
        System.out.print("if ");
        cond.print();
        System.out.println(" then");
        thenPart.print(indent + 1);
        if (elsePart != null) {
            for (int i = 0; i < indent; i++) System.out.print("    ");
            System.out.println("else");
            elsePart.print(indent + 1);
        }
        for (int i = 0; i < indent; i++) System.out.print("    ");
        System.out.println("end;");
    }

    public void exec() {
        if (cond.eval()) {
            thenPart.exec();
        } else if (elsePart != null) {
            elsePart.exec();
        }
    }
}
