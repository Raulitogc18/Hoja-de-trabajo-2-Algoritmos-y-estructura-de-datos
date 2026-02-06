public interface IPostfixCalculator {

    /**
     * @param expression expresión en notación postfix
     * @return resultado entero
     * @throws Exception si la expresión es inválida
     */
    int evaluate(String expression) throws Exception;
}
