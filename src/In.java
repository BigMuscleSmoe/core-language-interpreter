import java.util.ArrayList;

public class In {
    private ArrayList<Id> ids = new ArrayList<>();

    // <in> ::= read <id list>;
    public void parse() {
        Parser.expect(Core.READ);
        parseIdList();
        Parser.expect(Core.SEMICOLON);
    }

    private void parseIdList() {
        String name = Parser.idName();
        ids.add(Id.get(name));  // check declared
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
        System.out.print("read ");
        for (int i = 0; i < ids.size(); i++) {
            System.out.print(ids.get(i).getName());
            if (i + 1 < ids.size()) System.out.print(", ");
        }
        System.out.println(";");
    }

    public void exec() {
        for (Id id : ids) {
            int v = DataEnv.dataReader.nextInt();
            id.setValue(v);
        }
    }
}
