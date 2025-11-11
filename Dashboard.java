import javax.swing.*;
import java.awt.*;

public class Dashboard extends JFrame {
    public Dashboard() {
        setTitle("Hospital Management System - Dashboard");
        setSize(600, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(new GridLayout(2, 2, 20, 20));
        panel.setBackground(new Color(25, 25, 25));

        JButton doctorsBtn = new JButton("Manage Doctors");
        JButton patientsBtn = new JButton("Manage Patients");
        JButton appointmentsBtn = new JButton("Appointments");
        JButton billingBtn = new JButton("Billing");

        doctorsBtn.addActionListener(e -> new DoctorManagement());
        patientsBtn.addActionListener(e -> new PatientManagement());
        appointmentsBtn.addActionListener(e -> new AppointmentManagement());
        billingBtn.addActionListener(e -> new BillingSystem());

        panel.add(doctorsBtn);
        panel.add(patientsBtn);
        panel.add(appointmentsBtn);
        panel.add(billingBtn);
        add(panel);
    }
}