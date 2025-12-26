package main.java.org.example.task1;

/**
 * Листовий елемент виразу, що представляє змінну.
 * Під час обчислення звертається до Singleton VariableMap.
 */
public class VariableExpression implements ExpressionElement {
  private final String name;

  /**
   * Instantiates a new Variable expression.
   *
   * @param name the name
   */
  public VariableExpression(String name) {
    this.name = name;
  }

  @Override
  public double evaluate() {
    System.out.println("Обчислення змінної: " + name);
    return VariableMap.getInstance().getVariable(name);
  }
}
