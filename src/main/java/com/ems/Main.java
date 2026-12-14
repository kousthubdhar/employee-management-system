package com.ems;

import com.ems.db.Database;
import com.ems.ui.LoginFrame;
import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            Database.initialize();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, "Startup error: " + ex.getMessage());
            return;
        }
        SwingUtilities.invokeLater(() -> new LoginFrame().setVisible(true));
    }
}
