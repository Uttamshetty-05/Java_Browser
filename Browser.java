import java.awt.*;
import javax.swing.*;

public class Browser extends JFrame {

    private JTextField urlField;
    private JTextArea displayArea;
    private BrowserHistory history;

    public Browser() {
        history = new BrowserHistory();

        setTitle("Mini Browser");
        setSize(500, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        urlField = new JTextField(20);
        JButton goButton = new JButton("Go");
        JButton backButton = new JButton("Back");

        displayArea = new JTextArea();
        displayArea.setEditable(false);

        JPanel panel = new JPanel();
        panel.add(urlField);
        panel.add(goButton);
        panel.add(backButton);

        add(panel, BorderLayout.NORTH);
        add(new JScrollPane(displayArea), BorderLayout.CENTER);

        goButton.addActionListener(e -> {
            String url = urlField.getText();
            history.addPage(url);
            displayArea.setText("Loading: " + url);
        });

        backButton.addActionListener(e -> {
            displayArea.setText("Loading: "
                    + history.getLastPage());
        });

        setVisible(true);
    }

    public static void main(String[] args) {
        new Browser();
    }
}