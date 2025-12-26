package main.java.org.example.task1;

/**
 * Клієнтський клас, що ініціює обчислення виразу.
 */
public class ExpressionEvaluator {

  /**
   * Обчислює переданий вираз.
   *
   * @param expression кореневий елемент виразу
   * @return результат обчислення
   */
  public double calculate(ExpressionElement expression) {
    System.out.println("ExpressionEvaluator: Початок обчислення...");
    double result = expression.evaluate();
    System.out.println("ExpressionEvaluator: Обчислення завершено. Результат: " + result);
    return result;
  }
}
