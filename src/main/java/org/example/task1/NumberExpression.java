package main.java.org.example.task1;

/**
 * Клас, що представляє числову константу у виразі.
 * Частина шаблону Composite (Leaf).
 */
public class NumberExpression implements ExpressionElement {
  private final double value;

  /**
   * Instantiates a new Number expression.
   *
   * @param value the value
   */
  public NumberExpression(double value) {
    this.value = value;
  }

  @Override
  public double evaluate() {
    // Логування згідно вимог
    // System.out.println("Debug: evaluate() called on Number: " + value);
    return value;
  }
}