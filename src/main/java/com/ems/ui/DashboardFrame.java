package com.ems.ui;

import com.ems.dao.EmployeeDao;
import com.ems.model.Employee;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.SQLException;
import java.util.List;

public class DashboardFrame extends JFrame {
    private final EmployeeDao dao=new EmployeeDao();
    private final DefaultTableModel model=new DefaultTableModel(
        new String[]{"ID","Name","Email","Phone","Department","Designation","Salary","Joining Date"},0){
        public boolean isCellEditable(int r,int c){return false;}
    };
    private final JTable table=new JTable(model);
    private final JTextField search=new JTextField(20);

    public DashboardFrame(){
        setTitle("Employee Management System");setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(1050,600);setLocationRelativeTo(null);
        JLabel heading=new JLabel("Employee Management Dashboard");
        heading.setFont(new Font("SansSerif",Font.BOLD,23));
        JButton add=new JButton("Add Employee"), edit=new JButton("Update Selected"),
                del=new JButton("Delete Selected"), refresh=new JButton("Refresh"), logout=new JButton("Logout");
        JPanel top=new JPanel(new BorderLayout(10,10));top.setBorder(BorderFactory.createEmptyBorder(15,15,10,15));
        top.add(heading,BorderLayout.NORTH);
        JPanel tools=new JPanel(new FlowLayout(FlowLayout.LEFT));
        tools.add(new JLabel("Search:"));tools.add(search);tools.add(refresh);tools.add(add);tools.add(edit);tools.add(del);tools.add(logout);
        top.add(tools,BorderLayout.CENTER);
        add(top,BorderLayout.NORTH);add(new JScrollPane(table),BorderLayout.CENTER);
        refresh.addActionListener(e->load()); search.addActionListener(e->load());
        add.addActionListener(e->new EmployeeDialog(this,dao,null,this::load).setVisible(true));
        edit.addActionListener(e->editSelected());
        del.addActionListener(e->deleteSelected());
        logout.addActionListener(e->{dispose();new LoginFrame().setVisible(true);});
        load();
    }
    private int selectedId(){
        int row=table.getSelectedRow();
        if(row<0){JOptionPane.showMessageDialog(this,"Select an employee first.");return -1;}
        return (int)model.getValueAt(table.convertRowIndexToModel(row),0);
    }
    private void editSelected(){
        int id=selectedId();if(id<0)return;
        try{
            List<Employee> all=dao.findAll("");
            Employee found=all.stream().filter(x->x.getId()==id).findFirst().orElse(null);
            if(found!=null)new EmployeeDialog(this,dao,found,this::load).setVisible(true);
        }catch(SQLException ex){error(ex);}
    }
    private void deleteSelected(){
        int id=selectedId();if(id<0)return;
        if(JOptionPane.showConfirmDialog(this,"Delete employee ID "+id+"?","Confirm",JOptionPane.YES_NO_OPTION)==JOptionPane.YES_OPTION){
            try{dao.delete(id);load();}catch(SQLException ex){error(ex);}
        }
    }
    private void load(){
        try{
            model.setRowCount(0);
            for(Employee e:dao.findAll(search.getText()))
                model.addRow(new Object[]{e.getId(),e.getName(),e.getEmail(),e.getPhone(),e.getDepartment(),
                    e.getDesignation(),String.format("%.2f",e.getSalary()),e.getJoiningDate()});
        }catch(SQLException ex){error(ex);}
    }
    private void error(Exception ex){JOptionPane.showMessageDialog(this,ex.getMessage(),"Database error",JOptionPane.ERROR_MESSAGE);}
}
