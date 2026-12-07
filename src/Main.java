public class Main {
    /*Класс Main*/
    public static void main(String[] args) {

       EmployeeBook book = new EmployeeBook();

       System.out.println("===Добавление сотрудников===\n");

        book.addEmployee(new Employee("Иванов Иван Иванович", 1, 100));
        book.addEmployee(new Employee("Петров Петр Петрович", 2, 200));
        book.addEmployee(new Employee("Сидоров Сидор Сидорович", 1, 150));
        book.addEmployee(new Employee("Кузнецов Алексей Дмитриевич", 3, 300));
        book.addEmployee(new Employee("Смирнова Анна Владимировна", 2, 250));
        book.addEmployee(new Employee("Попов Дмитрий Сергеевич", 4, 400));
        book.addEmployee(new Employee("Васильева Мария Ивановна", 1, 120));
        book.addEmployee(new Employee("Новиков Андрей Павлович", 5, 450));
        book.addEmployee(new Employee("Морозов Виктор Николаевич", 3, 180));
        book.addEmployee(new Employee("Волкова Екатерина Александровна", 2, 220));
        book.addEmployee(new Employee("Лишний Сотрудник", 1, 300));

        System.out.println("\n");

        book.printAllEmployees();
        System.out.println("\n");

        System.out.println("Средняя зарплата: " + book.getAverageSalary() + "руб.\n");

        book.printTaxes("PROPORTIONAL");
        System.out.println();

        book.printTaxes("PROGRESSIVE");
        System.out.println("\n");

        book.indexSalariesByDepartment(1, 10);
        System.out.println("\n");

        book.findFirstEmployeeWithSalaryAbove(2,200);
        System.out.println("\n");

        book.printEmployeesWithSalaryBelow(300,3);
        System.out.println("\n");

        Employee testEmployee = new Employee("Тест", 1, 250);
        boolean hasEmployee = book.hasEmployee(testEmployee);
        System.out.println("Есть ли сотрудники с зарплатой 250?" + hasEmployee);
        System.out.println();

        Employee foundEmployee = book.getEmployeeById(3);
        if(foundEmployee != null){
            System.out.println("Сотрудник с id=3: " + foundEmployee.toString());
        }else{
            System.out.println("Сотрудник с id=3 найден");
        }
    }
}
