import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Calculatrice {
    private JFrame frame;
    private JTextField input;
    private String operator = "";
    private double operand1 = 0;

    public Calculatrice() {
        frame = new JFrame("Calculator");
        input = new JTextField();
        input.setEditable(false);

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(4, 4));

        String[] buttons = { "7", "8", "9", "/", 
                             "4", "5", "6", "*", 
                             "1", "2", "3", "-", 
                             "0", "C", "=", "+" };

        for (String text : buttons) {
            JButton button = new JButton(text);
            button.addActionListener(new ButtonClickListener());
            panel.add(button);
        }

        frame.add(input, BorderLayout.NORTH);
        frame.add(panel);

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(300, 400);
        frame.setVisible(true);
    }

    private class ButtonClickListener implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            String command = e.getActionCommand();
            if (command.charAt(0) >= '0' && command.charAt(0) <= '9') {
                input.setText(input.getText() + command);
            } else if (command.charAt(0) == 'C') {
                input.setText("");
                operator = "";
                operand1 = 0;
            } else if (command.charAt(0) == '=') {
                double operand2 = Double.parseDouble(input.getText());
                double result = 0;
                switch (operator) {
                    case "+": result = operand1 + operand2; break;
                    case "-": result = operand1 - operand2; break;
                    case "*": result = operand1 * operand2; break;
                    case "/": result = operand1 / operand2; break;
                }
                input.setText(String.valueOf(result));
                operator = "";
            } else {
                operator = command;
                operand1 = Double.parseDouble(input.getText());
                input.setText("");
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Calculatrice());
    }
}