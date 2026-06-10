package sistemas;

import javax.swing.SwingUtilities;

public class TesteTela {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                TelaMenu menu = new TelaMenu();
                menu.setVisible(true);
            }
        });
    }
}