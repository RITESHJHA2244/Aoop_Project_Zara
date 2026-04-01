package ZARA;

import java.util.*;

public class IfInstruction implements Instruction {
    private Expression expression;
    private List<Instruction> body = new ArrayList<>();

    public IfInstruction(Expression expression, List<Instruction> body) {
        this.expression = expression;
        this.body = body;
    }

    @Override
    public void execute(Environment env) {
        Object val = expression.evaluate(env);

        // ✅ Safe type check
        if (!(val instanceof Boolean)) {
            throw new RuntimeException("Condition must be boolean");
        }

        boolean result = (Boolean) val;

        if (result) {
            for (Instruction ins : body) {
                ins.execute(env);
            }
        }
    }
}