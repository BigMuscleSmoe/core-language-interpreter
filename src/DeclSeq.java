public class DeclSeq {
    private Decl decl;
    private DeclSeq more;

    // <decl seq> ::= <decl> | <decl> <decl seq>
    public void parse() {
        decl = new Decl();
        decl.parse();
        if (Parser.currentToken() == Core.INT) {
            more = new DeclSeq();
            more.parse();
        }
    }

    public void print(int indent) {
        decl.print(indent);
        if (more != null) {
            more.print(indent);
        }
    }

    public void exec() {
        // nothing at runtime
    }
}
