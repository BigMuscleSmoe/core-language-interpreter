public class Decl {
    private IdList idList;

    // <decl> ::= int <id list>;
    public void parse() {
        Parser.expect(Core.INT);
        idList = new IdList();
        idList.parseDecl();
        Parser.expect(Core.SEMICOLON);
    }

    public void print(int indent) {
        printIndent(indent);
        System.out.print("int ");
        idList.print();
        System.out.println(";");
    }

    public void exec() {
        // nothing to do; Ids already declared during parse
    }

    private void printIndent(int n) {
        for (int i = 0; i < n; i++) System.out.print("    ");
    }
}
