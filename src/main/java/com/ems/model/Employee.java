package com.ems.model;

public class Employee {
    private int id;
    private String name, email, phone, department, designation, joiningDate;
    private double salary;

    public Employee(int id, String name, String email, String phone, String department,
                    String designation, double salary, String joiningDate) {
        this.id=id; this.name=name; this.email=email; this.phone=phone;
        this.department=department; this.designation=designation;
        this.salary=salary; this.joiningDate=joiningDate;
    }
    public Employee(String name, String email, String phone, String department,
                    String designation, double salary, String joiningDate) {
        this(0,name,email,phone,department,designation,salary,joiningDate);
    }
    public int getId(){return id;} public String getName(){return name;}
    public String getEmail(){return email;} public String getPhone(){return phone;}
    public String getDepartment(){return department;} public String getDesignation(){return designation;}
    public double getSalary(){return salary;} public String getJoiningDate(){return joiningDate;}
}
