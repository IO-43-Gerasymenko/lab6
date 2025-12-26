package main.java.org.example.task1;

/**
 * Вузловий елемент виразу (Composite), що містить оператор та операнди.
 * Делегує обчислення своїм піделементам.
 */
public class CompositeExpression implements ExpressionElement {
  private final ExpressionElement left;
  private final ExpressionElement right;
  private final char operator;

  /**
   * Instantiates a new Composite expression.
   *
   * @param left     the left
   * @param right    the right
   * @param operator the operator
   */
  public CompositeExpression(ExpressionElement left, ExpressionElement right, char operator) {
    this.left = left;
    this.right = right;
    this.operator = operator;
  }

  @Override
  public double evaluate() {
    System.out.println("Виконується операція: " + operator);
    double leftVal = left.evaluate();
    double rightVal = right.evaluate();

    switch (operator) {
      case '+': return leftVal + rightVal;
      case '-': return leftVal - rightVal;
      case '*': return leftVal * rightVal;
      case '/':
        if (rightVal == 0) throw new ArithmeticException("Ділення на нуль");
        return leftVal / rightVal;
      default: throw new UnsupportedOperationException("Оператор " + operator + " не підтримується");
    }
  }
}