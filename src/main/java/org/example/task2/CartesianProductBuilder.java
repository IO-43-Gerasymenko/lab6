package main.java.org.example.task2;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Конкретна реалізація Будівельника для створення Прямого добутку (Cartesian Product).
 * Поєднує кожен рядок першої таблиці з кожним рядком другої.
 */
public class CartesianProductBuilder implements ProductBuilder {
  private RelationTable resultTable;

  /**
   * Instantiates a new Cartesian product builder.
   */
  public CartesianProductBuilder() {
    // Результат поки що не ініціалізований
  }

  @Override
  public void combineRows(RelationTable t1, RelationTable t2) {
    System.out.println("CartesianBuilder: Початок формування прямого добутку таблиць "
            + t1.getName() + " та " + t2.getName());

    // 1. Формування нових колонок (об'єднання)
    List<String> newColumns = new ArrayList<>(t1.getColumns());
    // Щоб уникнути колізій, можна було б додавати префікси,
    // але для простоти додаємо як є (унікальні)
    for(String col : t2.getColumns()) {
      if(!newColumns.contains(col)) {
        newColumns.add(col);
      } else {
        newColumns.add(col + "_2"); // просте вирішення колізії імен
      }
    }

    String newName = t1.getName() + "_CROSS_" + t2.getName();
    resultTable = new RelationTable(newName, newColumns);

    // 2. Декартовий добуток рядків
    for (Map<String, Object> row1 : t1.getRows()) {
      for (Map<String, Object> row2 : t2.getRows()) {
        Map<String, Object> combinedRow = new HashMap<>(row1);

        // Додавання даних з другого рядка
        for(String col : t2.getColumns()) {
          String targetCol = newColumns.contains(col) ? col : col + "_2";
          combinedRow.put(targetCol, row2.get(col));
        }

        resultTable.addRow(combinedRow);
      }
    }
    System.out.println("CartesianBuilder: Сформовано " + resultTable.getRows().size() + " комбінованих рядків.");
  }

  @Override
  public RelationTable build() {
    System.out.println("CartesianBuilder: Повернення готової таблиці.");
    return resultTable;
  }
}
