package terminal_operations;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class PartitioningByExample {

    public static void main(String[] args){
        List<Employee> employees = Arrays.asList(
                new Employee("Nizar", "HR", 70000),
                new Employee("Khabib Nurmagamedov", "IT", 120000),
                new Employee("Shahid Afridi", "HR", 60000),
                new Employee("Waseem", "IT", 100000),
                new Employee("Imran Khan", "Finance", 80000)
        );

        // Partition Numbers into Even and Odd
        Map<Boolean, List<Employee>> partitionedBySalary =
                employees.stream()
                .collect(Collectors.partitioningBy(employee -> employee.getSalary() > 70000));

        System.out.println("Employees with Salary > 70000 :");
        partitionedBySalary.get(true).forEach(System.out::println);

        System.out.println("\nEmployees with Salary <= 70000 :");
        partitionedBySalary.get(false).forEach(System.out::println);
    }

}