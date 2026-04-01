package ZARA;

import java.util.*;

public class Parser {
    private List<Token> tokens;
    private int current = 0;

    public Parser(List<Token> tokens) {
        this.tokens = tokens;
    }

    public List<Instruction> parse() {
        List<Instruction> instructions = new ArrayList<>();

        while (!isAtEnd()) {
            if (match(TokenType.NEWLINE)) continue;
            instructions.add(parseStatement());
        }

        return instructions;
    }

    private Instruction parseStatement() {

        if (match(TokenType.SET)) return parseAssign();

        if (match(TokenType.SHOW)) return parsePrint();

        if (match(TokenType.WHEN)) return parseIf();

        if (match(TokenType.LOOP)) return parseLoop();

        throw new RuntimeException("Unexpected token: " + peek().getValue());
    }

    // ================= ASSIGN =================
    private Instruction parseAssign() {
        Token name = consume(TokenType.IDENTIFIER, "Expected variable name");
        consume(TokenType.EQUAL, "Expected '='");

        Expression expr = parseExpression();
        return new AssignInstruction(name.getValue(), expr);
    }

    // ================= PRINT =================
    private Instruction parsePrint() {
        Expression expr = parseExpression();
        return new PrintInstruction(expr);
    }

    // ================= IF =================
    private Instruction parseIf() {
        Expression condition = parseExpression();
        consume(TokenType.COLON, "Expected ':'");

        List<Instruction> body = new ArrayList<>();

        // 🔥 FIXED BODY PARSING
        if (!check(TokenType.NEWLINE) && !check(TokenType.EOF)) {
            body.add(parseStatement());
        }

        return new IfInstruction(condition, body);
    }

    // ================= LOOP =================
    private Instruction parseLoop() {
        Expression count = parseExpression();
        consume(TokenType.COLON, "Expected ':'");

        List<Instruction> body = new ArrayList<>();

        // 🔥 FIXED BODY PARSING
        if (!check(TokenType.NEWLINE) && !check(TokenType.EOF)) {
            body.add(parseStatement());
        }

        return new RepeatInstruction(count, body);
    }

    // ================= EXPRESSIONS =================
    private Expression parseExpression() {
        Expression expr = parseTerm();

        while (match(TokenType.SUM, TokenType.SUB,
                TokenType.GREATER, TokenType.LESS,
                TokenType.EQUAL_EQUAL, TokenType.NOT_EQUAL,
                TokenType.GREATER_EQUAL, TokenType.LESS_EQUAL)) {

            Token op = previous();
            Expression right = parseTerm();
            expr = new BinaryOpNode(expr, op.getValue(), right);
        }

        return expr;
    }

    private Expression parseTerm() {
        Expression expr = parseFactor();

        while (match(TokenType.MUL, TokenType.DIVIDE)) {
            Token op = previous();
            Expression right = parseFactor();
            expr = new BinaryOpNode(expr, op.getValue(), right);
        }

        return expr;
    }

    private Expression parseFactor() {
        if (match(TokenType.NUMBER)) {
            return new NumberNode(Double.parseDouble(previous().getValue()));
        }

        if (match(TokenType.STRING)) {
            return new StringNode(previous().getValue());
        }

        if (match(TokenType.IDENTIFIER)) {
            return new VariableNode(previous().getValue());
        }

        throw new RuntimeException("Invalid expression");
    }

    // ================= HELPERS =================
    private boolean match(TokenType... types) {
        for (TokenType type : types) {
            if (check(type)) {
                current++;
                return true;
            }
        }
        return false;
    }

    private boolean check(TokenType type) {
        if (isAtEnd()) return false;
        return tokens.get(current).getType() == type;
    }

    private Token consume(TokenType type, String msg) {
        if (check(type)) return tokens.get(current++);
        throw new RuntimeException(msg);
    }

    private boolean isAtEnd() {
        return tokens.get(current).getType() == TokenType.EOF;
    }

    private Token previous() {
        return tokens.get(current - 1);
    }

    private Token peek() {
        return tokens.get(current);
    }
}