public class Loop {
    private Cond cond;
    private StmtSeq body;

    // <loop> ::= while <cond> loop <stmt seq> end;
    public void parse() {
        Parser.expect(Core.WHILE);
        cond = new Cond();
        cond.parse();
        Parser.expect(Core.LOOP);
        body = new StmtSeq();
        body.parse();
        Parser.expect(Core.END);
        Parser.expect(Core.SEMICOLON);
    }

    public void print(int indent) {
        for (int i = 0; i < indent; i++) System.out.print("    ");
        System.out.print("while ");
        cond.print();
        System.out.println(" loop");
        body.print(indent + 1);
        for (int i = 0; i < indent; i++) System.out.print("    ");
        System.out.println("end;");
    }

    public void exec() {
        while (cond.eval()) {
            body.exec();
        }
    }
}
