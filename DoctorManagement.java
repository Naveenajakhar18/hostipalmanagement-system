import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class DoctorManagement extends JFrame {
    JTextField nameField, specField, phoneField;

    public DoctorManagement() {
        setTitle("Doctor Management");
        setSize(400, 300);
        setLayout(new GridLayout(5, 2));
        setLocationRelativeTo(null);

        add(new JLabel("Name:"));
        nameField = new JTextField();
        add(nameField);
        add(new JLabel("Specialization:"));
        specField = new JTextField();
        add(specField);
        add(new JLabel("Phone:"));
        phoneField = new JTextField();
        add(phoneField);

        JButton addBtn = new JButton("Add Doctor");
        addBtn.addActionListener(e -> addDoctor());
        add(addBtn);
        setVisible(true);
    }

    private void addDoctor() {
        try (Connection conn = Database.connect();
             PreparedStatement ps = conn.prepareStatement("INSERT INTO doctors (name, specialization, phone) VALUES (?, ?, ?)")) {
            ps.setString(1, nameField.getText());
            ps.setString(2, specField.getText());
            ps.setString(3, phoneField.getText());
            ps.executeUpdate();
            JOptionPane.showMessageDialog(this, "Doctor added!");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}