public enum Core {
    PROGRAM(1),
    BEGIN(2),
    END(3),
    INT(4),
    IF(5),
    THEN(6),
    ELSE(7),
    WHILE(8),
    LOOP(9),
    READ(10),
    WRITE(11),

    SEMICOLON(12),
    COMMA(13),
    EQUAL(14),
    NOT(15),
    LBRACKET(16),
    RBRACKET(17),
    AND(18),
    OR(19),
    LPAREN(20),
    RPAREN(21),
    PLUS(22),
    MINUS(23),
    MULT(24),

    NEQ(25),
    EQ(26),
    LT(27),
    GT(28),
    LTE(29),
    GTE(30),

    INTCONST(31),
    ID(32),
    EOF(33),
    ERROR(34);

    public final int code;

    Core(int code) {
        this.code = code;
    }

    public static Core fromCode(int code) {
        for (Core c : Core.values()) {
            if (c.code == code) return c;
        }
        System.err.println("Unknown token code: " + code);
        System.exit(1);
        return null;
    }
}
