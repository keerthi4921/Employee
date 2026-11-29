public class Main {
    public static void main(String[] args) {

        EmployeeDAO dao = new EmployeeDAO();

        Employee e1 = new Employee(
            101, "Ravi", "Developer", 30000, "IT"
        );

        dao.insertEmployee(e1);

        System.out.println("Employee details:");
        dao.searchEmployee(101);

        dao.updateSalary(101, 40000.0);

        System.out.println("After salary update:");
        dao.searchEmployee(101);

        dao.updateSalary(101, 10);

        System.out.println("After 10% increment:");
        dao.searchEmployee(101);
    }
}