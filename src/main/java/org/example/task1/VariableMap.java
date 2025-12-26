package main.java.org.example.task1;

import java.util.HashMap;
import java.util.Map;

/**
 * Клас, що зберігає карту змінних. Реалізовано як Singleton.
 * Забезпечує існування лише одного екземпляра сховища змінних.
 */
public class VariableMap {
  private static VariableMap instance;
  private final Map<String, Double> variables;

  /**
   * Приватний конструктор для запобігання створення об'єктів ззовні.
   */
  private VariableMap() {
    System.out.println("Ініціалізація Singleton сховища змінних (VariableMap)...");
    variables = new HashMap<>();
  }

  /**
   * Повертає єдиний екземпляр класу.
   *
   * @return instance VariableMap
   */
  public static synchronized VariableMap getInstance() {
    if (instance == null) {
      instance = new VariableMap();
    }
    return instance;
  }

  /**
   * Додає або оновлює значення змінної.
   *
   * @param name  назва змінної
   * @param value значення змінної
   */
  public void setVariable(String name, double value) {
    System.out.println("VariableMap: встановлено " + name + " = " + value);
    variables.put(name, value);
  }

  /**
   * Отримує значення змінної.
   *
   * @param name назва змінної
   * @return значення
   * @throws IllegalArgumentException якщо змінна не знайдена
   */
  public double getVariable(String name) {
    if (!variables.containsKey(name)) {
      throw new IllegalArgumentException("Змінна " + name + " не визначена!");
    }
    return variables.get(name);
  }
}