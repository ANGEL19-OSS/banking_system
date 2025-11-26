public class Main {
    public static void main(String[] args) {
        BankManager manager = new BankManager();
        javax.swing.SwingUtilities.invokeLater(() -> {
            new LoginPage(manager).setVisible(true);
        });
    }
}
