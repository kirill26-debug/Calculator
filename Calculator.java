import java.util.ArrayList;
import java.util.Scanner;

public class Calculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<String> examples = new ArrayList<>();

        while (true) {
            try {
                System.out.println("\tКалькулятор с историей\n===============================");

                System.out.println("1.Калькулятор");
                System.out.println("2.История операций");
                System.out.println("3.Выход");

                System.out.print("Выберите действие: ");
                int choiceUserDisplay =scanner.nextInt();

                switch (choiceUserDisplay) {
                  case 1 ->{
                      System.out.print("Введите 1 число: ");
                      double number = scanner.nextDouble();
                      System.out.print("Введите 2 число: ");
                      double number2 = scanner.nextDouble();
                      System.out.print("Введите оператор (+, -, *, /): ");
                      char operator = scanner.next().charAt(0);

                      double result = 0;
                      boolean valid = true;

                      switch (operator) {
                          case '+' -> result = number + number2;
                          case '-' -> result = number - number2;
                          case '*' -> result = number * number2;
                          case '/' -> {
                              if (number2 == 0) {
                                  System.out.println("Деление на ноль! Заново");
                                  valid = false;
                              } else {
                                  result = number / number2;
                              }
                          }
                          default -> {
                              System.out.println("Неверный оператор!");
                              valid = false;
                          }
                      }

                      if(valid){
                          String allString = String.format("%f %c %f = %.2f", number, operator, number2, result);
                          examples.add(allString);
                          System.out.println(String.format("\nОТВЕТ: %.2f %c %.2f = %.2f\n", number, operator, number2, result));
                      }
                  }
                  case 2 ->{
                      if(examples.isEmpty()){
                          System.out.println("История пуста!");
                      } else{
                          System.out.println("\tИстория операций");
                          for(int i = 0; i < examples.size(); i++){
                              System.out.println((i + 1) + ". " + examples.get(i));
                          }
                          System.out.println();
                      }
                  }
                  case 3 -> {
                      System.out.println("\tПока!");
                      scanner.close();
                      return;
                  }
                  default -> System.out.println("Неверный выбор!");
                };
            } catch(Exception e){
                System.out.println(e.getMessage());
            }
        }
    }
}
