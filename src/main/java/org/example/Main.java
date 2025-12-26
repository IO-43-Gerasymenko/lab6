package main.java.org.example;


import main.java.org.example.task1.*;
import main.java.org.example.task2.*;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/**
 * The type Main.
 */
public class Main {

    /**
     * The entry point of application.
     *
     * @param args the input arguments
     */
    public static void main(String[] args) {
        // Запуск демонстрації Завдання 1
        runTask1();

        System.out.println("\n\n" + "=".repeat(50) + "\n\n");

        // Запуск демонстрації Завдання 2
        runTask2();
    }

    /**
     * Логіка виконання Завдання 1: Алгебраїчний вираз (Composite + Singleton)
     */
    private static void runTask1() {
        System.out.println(">>> ЗАВДАННЯ 1: Composite + Singleton (Алгебраїчний вираз)");

        // 1. Отримання Singleton карти змінних та ініціалізація
        VariableMap varMap = VariableMap.getInstance();
        varMap.setVariable("x", 10.0);
        varMap.setVariable("y", 5.0);
        System.out.println("Змінні ініціалізовано: x=10.0, y=5.0");

        // 2. Створення виразу: (x + 2) * y
        // Побудова (x + 2)
        ExpressionElement xExpr = new VariableExpression("x");
        ExpressionElement twoExpr = new NumberExpression(2.0);
        ExpressionElement sumExpr = new CompositeExpression(xExpr, twoExpr, '+');

        // Побудова фінального виразу * y
        ExpressionElement yExpr = new VariableExpression("y");
        ExpressionElement finalExpr = new CompositeExpression(sumExpr, yExpr, '*');

        // 3. Обчислення через Evaluator
        System.out.println("Обчислення виразу: (x + 2) * y");
        ExpressionEvaluator evaluator = new ExpressionEvaluator();
        double result = evaluator.calculate(finalExpr);

        // 4. Перевірка Singleton (технічна частина)
        System.out.println("Результат: " + result);
    }

    /**
     * Логіка виконання Завдання 2: Реляційні таблиці (Builder)
     */
    private static void runTask2() {
        System.out.println(">>> ЗАВДАННЯ 2: Builder (Прямий добуток таблиць)");

        // 1. Створення першої таблиці (Users)
        RelationTable users = new RelationTable("Users", Arrays.asList("ID", "Name"));
        Map<String, Object> u1 = new HashMap<>(); u1.put("ID", 1); u1.put("Name", "Ivan");
        Map<String, Object> u2 = new HashMap<>(); u2.put("ID", 2); u2.put("Name", "Maria");
        users.addRow(u1);
        users.addRow(u2);

        users.display();

        // 2. Створення другої таблиці (Roles)
        RelationTable roles = new RelationTable("Roles", Arrays.asList("Role", "AccessLevel"));
        Map<String, Object> r1 = new HashMap<>(); r1.put("Role", "Admin"); r1.put("AccessLevel", 10);
        Map<String, Object> r2 = new HashMap<>(); r2.put("Role", "Guest"); r2.put("AccessLevel", 1);
        roles.addRow(r1);
        roles.addRow(r2);

        roles.display();

        // 3. Використання Будівельника
        System.out.println("\n--- Побудова Cartesian Product ---");
        ProductBuilder builder = new CartesianProductBuilder();

        // Крок побудови (з'єднання)
        builder.combineRows(users, roles);

        // Отримання результату
        RelationTable result = builder.build();

        // 4. Вивід результату
        result.display();
    }
}