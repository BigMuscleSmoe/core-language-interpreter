public class StmtSeq {
    private Stmt stmt;
    private StmtSeq more;

    // <stmt seq> ::= <stmt> | <stmt> <stmt seq>
    public void parse() {
        stmt = new Stmt();
        stmt.parse();
        Core t = Parser.currentToken();
        if (t == Core.ID || t == Core.IF || t == Core.WHILE ||
            t == Core.READ || t == Core.WRITE) {
            more = new StmtSeq();
            more.parse();
        }
    }

    public void print(int indent) {
        stmt.print(indent);
        if (more != null) {
            more.print(indent);
        }
    }

    public void exec() {
        stmt.exec();
        if (more != null) {
            more.exec();
        }
    }
}
