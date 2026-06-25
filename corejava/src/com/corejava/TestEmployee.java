package com.corejava;

public class TestEmployee {

    public static void main(String[] args) {

        Manager m = new Manager(1500, 800);

        Clerk c = new Clerk(1200, 400);

        showSalary(m);
        showSalary(c);
    }

    public static void showSalary(Employee e) {
        System.out.println("Employee Salary : " + e.getSalary());
    }
}