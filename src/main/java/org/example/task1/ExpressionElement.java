package main.java.org.example.task1;

import java.util.HashMap;
import java.util.Map;

/**
 * Інтерфейс, що представляє елемент алгебраїчного виразу.
 * Частина шаблону Composite (Component).
 */
public interface ExpressionElement {
  /**
   * Обчислює значення елемента.
   *
   * @return результат обчислення (double)
   */
  double evaluate();
}