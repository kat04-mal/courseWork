public class Employee {
    private String surname;
    private String name;
    private String patronymic;
    private int department;
    private int salary;
    private static int idEmployee = 0;
    private int id;

    public Employee(String surname, String name, String patronymic, int department, int salary){
        this.id = idEmployee++;
        this.surname = surname;
        this.name = name;
        this.patronymic = patronymic;
        this.department = department;
        this.salary = salary;
    }

    public int getId(){
        return this.id;
    }

    public String getName(){
        return this.name;
    }

    public String getSurname(){
        return  this.surname;
    }

    public String getPatronymic(){
        return this.patronymic;
    }

    public int getDepartment(){
        return this.department;
    }

    public int getSalary(){
        return this.salary;
    }

    public void setDepartment(int department){
        this.department = department;
    }

    public void setSalary(int salary){
        this.salary = salary;
    }

    @Override
    public boolean equals (Object o){
        if (this == o){
            return true;
        }
        if (o == null || getClass() != o.getClass()){
            return false;
        }
        Employee employee = (Employee) o;
        return salary == employee.salary;
    }

    @Override
    public String toString(){
        return "Сотрудник: id = " + id + ", ФИО: " + surname + " " + name + " " + patronymic + ", отдел - " + department + ", зарплата - " + salary;
    }

    public void printShortInfo(){
        System.out.println("ФИО: " + surname + " " + name + " " + patronymic + " , зарплата: " + salary);
    }
}