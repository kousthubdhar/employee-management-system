package com.ems.ui;

import com.ems.dao.EmployeeDao;
import com.ems.model.Employee;
import javax.swing.*;
import java.awt.*;
import java.sql.SQLException;

public class EmployeeDialog extends JDialog {
    private final JTextField name=new JTextField(22),email=new JTextField(22),phone=new JTextField(22),
        department=new JTextField(22),designation=new JTextField(22),salary=new JTextField(22),date=new JTextField(22);
    public EmployeeDialog(JFrame owner, EmployeeDao dao, Employee employee, Runnable refresh){
        super(owner,employee==null?"Add Employee":"Update Employee",true);
        JPanel form=new JPanel(new GridLayout(0,2,8,8));form.setBorder(BorderFactory.createEmptyBorder(15,15,15,15));
        addField(form,"Full name",name);addField(form,"Email",email);addField(form,"Phone",phone);
        addField(form,"Department",department);addField(form,"Designation",designation);
        addField(form,"Salary",salary);addField(form,"Joining date (YYYY-MM-DD)",date);
        if(employee!=null){
            name.setText(employee.getName());email.setText(employee.getEmail());phone.setText(employee.getPhone());
            department.setText(employee.getDepartment());designation.setText(employee.getDesignation());
            salary.setText(String.valueOf(employee.getSalary()));date.setText(employee.getJoiningDate());
        }
        JButton save=new JButton("Save"),cancel=new JButton("Cancel");
        JPanel buttons=new JPanel();buttons.add(save);buttons.add(cancel);
        save.addActionListener(e->{
            try{
                String n=name.getText().trim(),em=email.getText().trim(),sal=salary.getText().trim();
                if(n.isEmpty()||em.isEmpty()||!em.matches("^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$"))
                    throw new IllegalArgumentException("Enter a name and a valid email.");
                double amount=Double.parseDouble(sal);
                if(amount<0)throw new IllegalArgumentException("Salary cannot be negative.");
                String d=date.getText().trim();
                if(!d.isEmpty()&&!d.matches("\\d{4}-\\d{2}-\\d{2}"))throw new IllegalArgumentException("Date must be YYYY-MM-DD.");
                Employee updated=new Employee(n,em,phone.getText().trim(),department.getText().trim(),
                    designation.getText().trim(),amount,d);
                if(employee==null)dao.add(updated);else dao.update(employee.getId(),updated);
                refresh.run();dispose();
            }catch(NumberFormatException ex){JOptionPane.showMessageDialog(this,"Salary must be a number.");}
             catch(SQLException|IllegalArgumentException ex){JOptionPane.showMessageDialog(this,ex.getMessage(),"Unable to save",JOptionPane.ERROR_MESSAGE);}
        });
        cancel.addActionListener(e->dispose());
        add(form,BorderLayout.CENTER);add(buttons,BorderLayout.SOUTH);pack();setLocationRelativeTo(owner);
    }
    private void addField(JPanel p,String label,JTextField field){p.add(new JLabel(label));p.add(field);}
}
