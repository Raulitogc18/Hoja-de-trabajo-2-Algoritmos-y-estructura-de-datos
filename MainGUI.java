import calculator.*;
import stack.*;

import javax.swing.*;
import java.awt.*;
import java.io.*;

public class MainGUI extends JFrame {

    private JTextArea outputArea;

    public MainGUI() {
        setTitle("Calculadora Postfix");
        setSize(500, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JButton openButton = new JButton("Subir archivo .txt");
        openButton.addActionListener(e -> openFile());

        outputArea = new JTextArea();
        outputArea.setEditable(false);

        add(openButton, BorderLayout.NORTH);
        add(new JScrollPane(outputArea), BorderLayout.CENTER);
    }

    private void openFile() {
        JFileChooser chooser = new JFileChooser();
        int option = chooser.showOpenDialog(this);

        if (option == JFileChooser.APPROVE_OPTION) {
            processFile(chooser.getSelectedFile());
        }
    }

    private void processFile(File file) {
        outputArea.setText("");

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {

            IStack<Integer> stack = new StackVector<>();
            // intercambiable:
            // IStack<Integer> stack = new StackArrayList<>();

            IPostfixCalculator calculator = new PostfixCalculator(stack);

            String line;
            while ((line = br.readLine()) != null) {
                int result = calculator.evaluate(line);
                outputArea.append("Expresión: " + line + "\n");
                outputArea.append("Resultado: " + result + "\n\n");
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(
                    this,
                    "Error: " + e.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }
}
