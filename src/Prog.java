public class Prog {
    private DeclSeq declSeq;
    private StmtSeq stmtSeq;

    // <prog> ::= program <decl seq> begin <stmt seq> end
    public void parse() {
        Parser.expect(Core.PROGRAM);
        declSeq = new DeclSeq();
        declSeq.parse();
        Parser.expect(Core.BEGIN);
        stmtSeq = new StmtSeq();
        stmtSeq.parse();
        Parser.expect(Core.END);
    }

    public void print(int indent) {
        System.out.println("program");
        declSeq.print(indent + 1);
        printIndent(indent);
        System.out.println("begin");
        stmtSeq.print(indent + 1);
        printIndent(indent);
        System.out.println("end");
    }

    public void exec() {
        // declarations handled during parse (symbol table already built)
        stmtSeq.exec();
    }

    private void printIndent(int n) {
        for (int i = 0; i < n; i++) System.out.print("    ");
    }
}
