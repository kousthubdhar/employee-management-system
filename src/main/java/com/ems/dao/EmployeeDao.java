package com.ems.dao;

import com.ems.db.Database;
import com.ems.model.Employee;
import java.sql.*;
import java.util.*;

public class EmployeeDao {
    private static final String FIELDS = "name,email,phone,department,designation,salary,joining_date";

    public void add(Employee e) throws SQLException {
        String sql = "INSERT INTO employees("+FIELDS+") VALUES(?,?,?,?,?,?,?)";
        try (Connection c=Database.getConnection(); PreparedStatement p=c.prepareStatement(sql)) {
            bind(p,e); p.executeUpdate();
        }
    }
    public List<Employee> findAll(String search) throws SQLException {
        List<Employee> list=new ArrayList<>();
        String sql="SELECT * FROM employees WHERE name LIKE ? OR email LIKE ? OR department LIKE ? ORDER BY id DESC";
        try(Connection c=Database.getConnection(); PreparedStatement p=c.prepareStatement(sql)){
            String q="%"+(search==null?"":search.trim())+"%";
            p.setString(1,q); p.setString(2,q); p.setString(3,q);
            try(ResultSet r=p.executeQuery()){while(r.next()) list.add(map(r));}
        }
        return list;
    }
    public void update(int id, Employee e) throws SQLException {
        String sql="UPDATE employees SET name=?,email=?,phone=?,department=?,designation=?,salary=?,joining_date=? WHERE id=?";
        try(Connection c=Database.getConnection(); PreparedStatement p=c.prepareStatement(sql)){
            bind(p,e); p.setInt(8,id); p.executeUpdate();
        }
    }
    public void delete(int id) throws SQLException {
        try(Connection c=Database.getConnection(); PreparedStatement p=c.prepareStatement("DELETE FROM employees WHERE id=?")){
            p.setInt(1,id); p.executeUpdate();
        }
    }
    private void bind(PreparedStatement p, Employee e) throws SQLException {
        p.setString(1,e.getName()); p.setString(2,e.getEmail()); p.setString(3,e.getPhone());
        p.setString(4,e.getDepartment()); p.setString(5,e.getDesignation());
        p.setDouble(6,e.getSalary()); p.setString(7,e.getJoiningDate());
    }
    private Employee map(ResultSet r) throws SQLException {
        return new Employee(r.getInt("id"),r.getString("name"),r.getString("email"),
            r.getString("phone"),r.getString("department"),r.getString("designation"),
            r.getDouble("salary"),r.getString("joining_date"));
    }
}
