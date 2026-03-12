package terminal_operations;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class GroupingByExample {

    public static void main(String[] args){
        List<Employee> employees = Arrays.asList(
                new Employee("Nizar", "HR", 70000),
                new Employee("Khabib Nurmagamedov", "IT", 120000),
                new Employee("Shahid Afridi", "HR", 60000),
                new Employee("Waseem", "IT", 100000),
                new Employee("Imran Khan", "Finance", 80000)
        );

        // Group Employees by Department
        Map<String, List<Employee>> employeesByDepartment =
                employees.stream()
                .collect(Collectors.groupingBy(Employee::getDepartment));

        // Print the Grouped Employees
        employeesByDepartment.forEach((department, employeeList) -> {
            System.out.println("Department : " + department);
            employeeList.forEach(System.out::println);
        });
    }

}