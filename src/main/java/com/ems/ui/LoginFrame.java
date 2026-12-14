package com.ems.ui;

import com.ems.db.Database;
import javax.swing.*;
import java.awt.*;

public class LoginFrame extends JFrame {
    public LoginFrame() {
        setTitle("Employee Management - Login");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(390,250); setLocationRelativeTo(null); setResizable(false);
        JPanel p=new JPanel(new GridBagLayout()); p.setBorder(BorderFactory.createEmptyBorder(20,30,20,30));
        GridBagConstraints g=new GridBagConstraints(); g.insets=new Insets(7,7,7,7); g.fill=GridBagConstraints.HORIZONTAL;
        JLabel title=new JLabel("Employee Management System",SwingConstants.CENTER);
        title.setFont(new Font("SansSerif",Font.BOLD,18));
        JTextField user=new JTextField(18); JPasswordField pass=new JPasswordField(18);
        JButton login=new JButton("Login");
        g.gridx=0;g.gridy=0;g.gridwidth=2;p.add(title,g);
        g.gridwidth=1;g.gridy++;p.add(new JLabel("Username"),g);g.gridx=1;p.add(user,g);
        g.gridx=0;g.gridy++;p.add(new JLabel("Password"),g);g.gridx=1;p.add(pass,g);
        g.gridx=0;g.gridy++;g.gridwidth=2;p.add(login,g);
        login.addActionListener(e -> {
            if(Database.authenticate(user.getText().trim(),new String(pass.getPassword()))){
                dispose(); new DashboardFrame().setVisible(true);
            } else JOptionPane.showMessageDialog(this,"Invalid username or password","Login failed",JOptionPane.ERROR_MESSAGE);
        });
        getRootPane().setDefaultButton(login); setContentPane(p);
    }
}
