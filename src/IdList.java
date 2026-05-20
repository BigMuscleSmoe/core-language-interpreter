public class IdList {
    private Id id;
    private IdList more;

    // For <id list> in declarations
    public void parseDecl() {
        String name = Parser.idName();
        id = Id.declare(name);
        Parser.skipToken();

        if (Parser.currentToken() == Core.COMMA) {
            Parser.expect(Core.COMMA);
            more = new IdList();
            more.parseDecl();
        }
    }

    public void print() {
        System.out.print(id.getName());
        if (more != null) {
            System.out.print(", ");
            more.print();
        }
    }
}
