public class EmployeeBook {
    /*Класс Employeebook*/
    private final Employee[] employees = new Employee[10];

    public void printAllEmployees() {
        System.out.println("=== Список всех сотрудников ===");
        for (Employee employee : employees) {
            if (employee != null) {
                System.out.println(employee.toString());
            }
        }
    }

    public double getAverageSalary() {
        int count = 0;
        int totalSalary = 0;

        for (Employee employee : employees) {
            if (employee == null) {
                break;
            }
            totalSalary += employee.getSalary();
            count++;
        }

        if (count == 0) {
            return 0;
        }

        return (double) totalSalary / count;
    }

    public void printTaxes(String taxType) {
        System.out.println("=== Налоги (тип: " + taxType + ") ===");

        for (Employee employee : employees) {
            if (employee == null) {
                break;
            }

            int salary = employee.getSalary();
            double tax = 0;

            switch (taxType) {
                case "PROPORTIONAL":
                    tax = salary * 0.13;
                    break;

                case "PROGRESSIVE":
                    if (salary <= 150) {
                        tax = salary * 0.13;
                    } else if (salary <= 350) {
                        tax = salary * 0.17;
                    } else {
                        tax = salary * 0.21;
                    }
                    break;

                default:
                    System.out.println("Неизвестный тип налога: " + taxType);
                    return;
            }

            System.out.println(employee.getFullName() + ": зарплата " +
                    salary + ", налог " + tax + " руб.");
        }
    }

    public void indexSalariesByDepartment(int department, int percent) {
        System.out.println("=== Индексация зарплат отдела " + department + " на " + percent + "% ===");

        for (Employee employee : employees) {
            if (employee == null) {
                continue;
            }

            if (employee.getDepartment() != department) {
                continue;
            }

            int newSalary = employee.getSalary() + (employee.getSalary() * percent / 100);
            employee.setSalary(newSalary);

            System.out.println("Сотрудник " + employee.getFullName() +
                    ": зарплата изменена на " + newSalary);
        }
    }

    public void findFirstEmployeeWithSalaryAbove(int department, int salary) {
        System.out.println("=== Поиск сотрудника отдела " + department +
                " с зарплатой > " + salary + " ===");

        for (int i = 0; i < employees.length; i++) {
            Employee employee = employees[i];

            if (employee == null) {
                continue;
            }

            if (employee.getDepartment() == department &&
                    employee.getSalary() > salary) {
                System.out.println("Найден сотрудник под номером " + (i + 1) + ":");
                employee.printShortInfo();
                break;
            }
        }
    }

    public void printEmployeesWithSalaryBelow(int wage, int employeeNumber) {
        System.out.println("=== Сотрудники с зарплатой < " + wage + " (первые " +
                employeeNumber + ") ===");

        int count = 0;
        int i = 0;

        while (i < employees.length && count < employeeNumber) {
            Employee employee = employees[i];

            if (employee != null && employee.getSalary() < wage) {
                employee.printShortInfo();
                count++;
            }

            i++;

            if (count >= employeeNumber) {
                break;
            }
        }
    }

    public boolean hasEmployee(Employee employeeToFind) {
        for (Employee employee : employees) {
            if (employee != null && employee.equals(employeeToFind)) {
                return true;
            }
        }
        return false;
    }

    public boolean addEmployee(Employee newEmployee) {
        for (int i = 0; i < employees.length; i++) {
            if (employees[i] == null) {
                employees[i] = newEmployee;
                System.out.println("Сотрудник " + newEmployee.getFullName() +
                        " добавлен на позицию " + (i + 1));
                return true;
            }
        }
        System.out.println("Нет свободных мест для сотрудника " +
                newEmployee.getFullName());
        return false;
    }

    public Employee getEmployeeById(int id) {
        for (Employee employee : employees) {
            if (employee != null && employee.getId() == id) {
                return employee;
            }
        }
        return null;
    }
}