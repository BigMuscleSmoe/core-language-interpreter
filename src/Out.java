import java.util.ArrayList;

public class Out {
    private ArrayList<Id> ids = new ArrayList<>();

    // <out> ::= write <id list>;
    public void parse() {
        Parser.expect(Core.WRITE);
        parseIdList();
        Parser.expect(Core.SEMICOLON);
    }

    private void parseIdList() {
        String name = Parser.idName();
        ids.add(Id.get(name));
        Parser.skipToken();

        while (Parser.currentToken() == Core.COMMA) {
            Parser.expect(Core.COMMA);
            name = Parser.idName();
            ids.add(Id.get(name));
            Parser.skipToken();
        }
    }

    public void print(int indent) {
        for (int i = 0; i < indent; i++) System.out.print("    ");
        System.out.print("write ");
        for (int i = 0; i < ids.size(); i++) {
            System.out.print(ids.get(i).getName());
            if (i + 1 < ids.size()) System.out.print(", ");
        }
        System.out.println(";");
    }

    public void exec() {
        for (Id id : ids) {
            System.out.println(id.getName() + " = " + id.getValue());
        }
    }
}
