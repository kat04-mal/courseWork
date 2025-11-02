public class EmployeeBook {
    private Employee[] employees = new Employee[10];

    // 1. Получить список всех сотрудников со всеми данными, вывести в консоль
    public void printAllEmployees(){
        for (Employee e : employees){
            if (e != null){
                System.out.println(e.toString());
            }
        }
    }

    // 2. Подсчитать среднее значение зарплат (до первого null)
    public double averageSalary(){
        int sum = 0;
        int count  = 0;
        for (int i = 0; i < employees.length; i++){
            if (employees[i] == null){
                break;
            }
            sum += employees[i].getSalary();
            count++;
        }
        return count > 0 ? (double) sum / count : 0;
    }

    // 3. Вывести значения налогов
    public void printTaxes(String type){
        for (Employee e : employees){
            if (e != null){
                double tax = calculateTax(e.getSalary(), type);
                System.out.println(e.getSurname() + " " + e.getName() + " " + e.getPatronymic() + ": " + tax);
            }
        }
    }

    private double calculateTax(int salary, String type){
        switch (type){
            case "PROPORTIONAL":
                return salary * 0.13;
            case "PROGRESSIVE":
                if (salary <= 150){
                    return salary * 0.13;
                }
                else if (salary <= 350){
                    return salary * 0.17;
                }
                else {
                    return salary * 0.21;
                }
            default:
                return 0;
        }
    }

    // 4. Проиндексировать зарплату отдела на процент
    public void indexSalary(int department, double percent){
        for (Employee e: employees){
            if (e == null){
                continue;
            }
            if (e.getDepartment() != department){
                continue;
            }
            e.setSalary((int) (e.getSalary() * (1 + percent / 100)));
        }
    }

    // 5. Получить первого сотрудника отдела с зарплатой > указанной
    public void findFirstEmployee (int department, int minSalary){
        for (int i = 0; i < employees.length; i++){
            Employee e = employees[i];
            if (e != null && e.getDepartment() == department && e.getSalary() > minSalary){
                System.out.println("Индекс " + i + ": ");
                e.printShortInfo();
                break;
            }
        }
    }

    // 6. Вывести первые employeeNumber сотрудников с salary < wage
    public void printFirstN (int wage, int employeeNumber){
        int count = 0;
        int i = 0;
        while (i < employees.length && count < employeeNumber){
            Employee e = employees[i];
            if (e != null && e.getSalary() < wage){
                System.out.println(e.toString());
                count++;
            }
            i++;
        }
    }

    // 7. Проверить, есть ли сотрудник (по equals, т.е. по зарплате)
    public boolean contains(Employee emp){
        for (Employee e : employees){
            if (e != null && e.equals(emp)){
                return true;
            }
        }
        return false;
    }

    // 8. Добавить сотрудника
    public boolean addEmployee(Employee emp){
        for (int i = 0; i < employees.length; i++){
            if (employees[i] == null){
                employees[i] = emp;
                return true;
            }
        }
        return false;
    }

    // 9. Получить сотрудника по id
    public Employee getById (int id){
        for (Employee e : employees){
            if (e != null && e.getId() == id){
                return e;
            }
        }
        return null;
    }

}

