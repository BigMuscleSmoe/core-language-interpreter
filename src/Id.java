public class Id {
    private String name;
    private int value;
    private boolean initialized;

    private static Id[] table = new Id[1024];
    public static int idCount = 0;

    public static Id[] elds = table;  //need

    private Id(String name) {
        this.name = name;
        this.initialized = false;
    }

    public static Id declare(String name) {
        // multiple declaration check
        for (int i = 0; i < idCount; i++) {
            if (table[i].name.equals(name)) {
                System.err.println("Error: variable " + name +
                                   " declared more than once.");
                System.exit(1);
            }
        }
        Id id = new Id(name);
        table[idCount++] = id;
        return id;
    }

    public static Id get(String name) {
        for (int i = 0; i < idCount; i++) {
            if (table[i].name.equals(name)) {
                return table[i];
            }
        }
        System.err.println("Error: variable " + name +
                           " used before declaration.");
        System.exit(1);
        return null;
    }

    public void setValue(int v) {
        this.value = v;
        this.initialized = true;
    }

    public int getValue() {
        if (!initialized) {
            System.err.println("Runtime error: variable " + name +
                               " used before initialization.");
            System.exit(1);
        }
        return value;
    }

    public String getName() {
        return name;
    }
}

