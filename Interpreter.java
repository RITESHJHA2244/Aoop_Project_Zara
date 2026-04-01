package ZARA;

public class Interpreter {

    public void run(String sourceCode) {
        Tokenizer tokenizer = new Tokenizer(sourceCode);
        Parser parser = new Parser(tokenizer.tokenize());
        Environment env = new Environment();

        for (Instruction instruction : parser.parse()) {
            instruction.execute(env);
        }
    }

    public static void main(String[] args) {

        String code = """
            set x = 10
            when x > 5: show "big"
            loop 3: show x
        """;

        new Interpreter().run(code);
    }
}