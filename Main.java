public class Main {
    public static void main(String[] args) {
        Database.initialize();
        javax.swing.SwingUtilities.invokeLater(() -> new LoginFrame().setVisible(true));
    }
}