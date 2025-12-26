package main.java.org.example.task2;

/**
 * Інтерфейс Будівельника (Builder).
 * Визначає кроки для побудови результату операцій над таблицями.
 */
public interface ProductBuilder {
  /**
   * Комбінує рядки двох таблиць згідно з алгоритмом будівельника.
   *
   * @param t1 перша таблиця
   * @param t2 друга таблиця
   */
  void combineRows(RelationTable t1, RelationTable t2);

  /**
   * Повертає готову таблицю.
   *
   * @return RelationTable результат
   */
  RelationTable build();
}