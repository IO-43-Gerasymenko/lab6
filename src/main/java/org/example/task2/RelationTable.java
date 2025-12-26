package main.java.org.example.task2;

import java.util.*;

/**
 * Клас, що представляє реляційну таблицю.
 * Містить назву, список стовпців та колекцію рядків.
 */
public class RelationTable {
  private String name;
  private List<String> columns;
  private List<Map<String, Object>> rows;

  /**
   * Instantiates a new Relation table.
   *
   * @param name    the name
   * @param columns the columns
   */
  public RelationTable(String name, List<String> columns) {
    this.name = name;
    this.columns = new ArrayList<>(columns);
    this.rows = new ArrayList<>();
  }

  /**
   * Додає рядок до таблиці.
   *
   * @param row карта (назва колонки -> значення)
   */
  public void addRow(Map<String, Object> row) {
    // Заглушка бізнес-логіки з логуванням
    // System.out.println("RelationTable: Додавання рядка до " + name + " -> " + row);
    rows.add(row);
  }

  /**
   * Gets rows.
   *
   * @return the rows
   */
  public List<Map<String, Object>> getRows() {
    return rows;
  }

  /**
   * Gets columns.
   *
   * @return the columns
   */
  public List<String> getColumns() {
    return columns;
  }

  /**
   * Gets name.
   *
   * @return the name
   */
  public String getName() {
    return name;
  }

  /**
   * Виводить вміст таблиці у зручному вигляді.
   */
  public void display() {
    System.out.println("\nТаблиця: " + name);
    System.out.println("Стовпці: " + String.join(" | ", columns));
    System.out.println("----------------------------------------");
    for (Map<String, Object> row : rows) {
      List<String> values = new ArrayList<>();
      for (String col : columns) {
        values.add(String.valueOf(row.getOrDefault(col, "NULL")));
      }
      System.out.println(String.join(" | ", values));
    }
  }
}