public class Stmt {
    private int kind; // 1=assign,2=if,3=loop,4=in,5=out
    private Assign assign;
    private If ifStmt;
    private Loop loop;
    private In in;
    private Out out;

    // <stmt> ::= <assign> | <if> | <loop> | <in> | <out>
    public void parse() {
        Core t = Parser.currentToken();
        switch (t) {
            case ID:
                kind = 1;
                assign = new Assign();
                assign.parse();
                break;
            case IF:
                kind = 2;
                ifStmt = new If();
                ifStmt.parse();
                break;
            case WHILE:
                kind = 3;
                loop = new Loop();
                loop.parse();
                break;
            case READ:
                kind = 4;
                in = new In();
                in.parse();
                break;
            case WRITE:
                kind = 5;
                out = new Out();
                out.parse();
                break;
            default:
                System.err.println("Parse error: invalid start of <stmt>: " + t);
                System.exit(1);
        }
    }

    public void print(int indent) {
        switch (kind) {
            case 1: assign.print(indent); break;
            case 2: ifStmt.print(indent); break;
            case 3: loop.print(indent); break;
            case 4: in.print(indent); break;
            case 5: out.print(indent); break;
        }
    }

    public void exec() {
        switch (kind) {
            case 1: assign.exec(); break;
            case 2: ifStmt.exec(); break;
            case 3: loop.exec(); break;
            case 4: in.exec(); break;
            case 5: out.exec(); break;
        }
    }
}

