package com.corejava;

public class Clerk extends Employee {

    private double allowance;

    public Clerk(double salary, double allowance) {
        super(salary);
        this.allowance = allowance;
    }

    @Override
    public double getSalary() {
        return salary + allowance;
    }
}