public class PostfixCalculator implements IPostfixCalculator {

    private IStack<Integer> stack;

    public PostfixCalculator(IStack<Integer> stack) {
        this.stack = stack;
    }

    @Override
    public int evaluate(String expression) {
        String[] tokens = expression.split(" ");

        for (String token : tokens) {

            if (token.matches("\\d")) {
                stack.push(Integer.parseInt(token));
            } else if (isOperator(token)) {

                if (stack.size() < 2) {
                    throw new CalculatorException("Operandos insuficientes");
                }

                int b = stack.pop();
                int a = stack.pop();
                int result = operate(a, b, token);
                stack.push(result);

            } else {
                throw new CalculatorException("Token inválido: " + token);
            }
        }

        if (stack.size() != 1) {
            throw new CalculatorException("Expresión mal formada");
        }

        return stack.pop();
    }

    private boolean isOperator(String op) {
        return "+-*/".contains(op);
    }

    private int operate(int a, int b, String op) {

        switch (op) {
            case "+":
                return a + b;
            case "-":
                return a - b;
            case "*":
                return a * b;
            case "/":
                if (b == 0) {
                    throw new CalculatorException("División entre cero");
                }
                return a / b;
            default:
                throw new CalculatorException("Operador desconocido");
        }
    }
}
