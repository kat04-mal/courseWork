import java.time.LocalDate;
import java.util.Arrays;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args){
        EmployeeBook book = new EmployeeBook();
        Employee[] employees = new Employee[11];
        employees[0] = new Employee("Иванов" , "Иван" ,"Иванович"  ,1, 150);
        employees[1] = new Employee("Петров", "Петр", "Петрович", 2, 250);
        employees[2] = new Employee("Романов", "Роман", "Игоревич", 3,350);
        employees[3] = new Employee("Алексеев", "Николай", "Вадимович", 4, 450);
        employees[4] = new Employee("Николаев", "Алексей", "Владимирович", 5, 200);
        employees[5] = new Employee("Титова", "Оксана", "Олеговна", 1, 300);
        employees[6] = new Employee("Русланова", "Полина", "Георгиевна", 2, 400);
        employees[7] = new Employee("Серикова", "Дарья", "Юрьевна", 3, 80);
        employees[8] = new Employee("Попов", "Егор", "Евгеньевич", 4, 280);
        employees[9] = new Employee("Евсеева", "Мария", "Владиславовна", 5, 310);
        for (int i = 0; i < employees.length; i++){
            boolean added = book.addEmployee(employees[i]);
            System.out.println("Добавление: " + added);

        }

        System.out.println("\nВсе сотрудники:");
        book.printAllEmployees();

        System.out.println("\nСредняя зарплата: " + book.averageSalary());

        System.out.println("\nПропорциональные налоги:");
        book.printTaxes("PROPORTIONAL");

        System.out.println("\nПрогрессивные налоги:");
        book.printTaxes("PROGRESSIVE");

        System.out.println("\nИндексация заработной платы для отдела 1 на 10%:");
        book.indexSalary(1, 10);
        book.printAllEmployees();

        System.out.println("\nПервый сотрудник в отделе 3 с зарплатой > 100:");
        book.findFirstEmployee(3, 100);

        System.out.println("\nПервые 3 сотрудника с зарплатой < 200:");
        book.printFirstN(200, 3);

        Employee testEmp = new Employee("Егоров","Иван","Викторович", 1, 150);
        System.out.println("\nСодержит сотрудника с зарплатой 150: " + book.contains(testEmp));

        System.out.println("\nСотрудник id 5: " + book.getById(5));
    }
}