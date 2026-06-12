import javax.swing.*;
import java.awt.event.*;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class CalculatorClient {
    private static Calculator calculator;
    private static double lastResult = 0; // To store the last result

    public static void main(String[] args) {
        try {
            Registry registry = LocateRegistry.getRegistry("localhost", 1099);
            calculator = (Calculator) registry.lookup("CalculatorService");

            JFrame frame = new JFrame("RMI Arithmetic Calculator");
            frame.setSize(400, 300);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setLayout(null);

            JLabel label1 = new JLabel("Enter first number:");
            label1.setBounds(50, 30, 150, 25);
            frame.add(label1);

            JTextField text1 = new JTextField();
            text1.setBounds(200, 30, 100, 25);
            frame.add(text1);

            JLabel label2 = new JLabel("Enter second number:");
            label2.setBounds(50, 70, 150, 25);
            frame.add(label2);

            JTextField text2 = new JTextField();
            text2.setBounds(200, 70, 100, 25);
            frame.add(text2);

            JButton addButton = new JButton("Add");
            addButton.setBounds(50, 120, 80, 30);
            frame.add(addButton);

            JButton subButton = new JButton("Subtract");
            subButton.setBounds(140, 120, 100, 30);
            frame.add(subButton);

            JButton mulButton = new JButton("Multiply");
            mulButton.setBounds(250, 120, 100, 30);
            frame.add(mulButton);

            JButton divButton = new JButton("Divide");
            divButton.setBounds(140, 160, 100, 30);
            frame.add(divButton);

            JButton resultButton = new JButton("Result");
            resultButton.setBounds(250, 160, 100, 30);
            frame.add(resultButton);

            JLabel resultLabel = new JLabel("Result: ");
            resultLabel.setBounds(50, 210, 300, 25);
            frame.add(resultLabel);

            addButton.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    performOperation("add", text1, text2, resultLabel);
                }
            });

            subButton.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    performOperation("subtract", text1, text2, resultLabel);
                }
            });

            mulButton.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    performOperation("multiply", text1, text2, resultLabel);
                }
            });

            divButton.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    performOperation("divide", text1, text2, resultLabel);
                }
            });

            resultButton.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    resultLabel.setText("Last Result: " + lastResult);
                }
            });

            frame.setVisible(true);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static void performOperation(String operation, JTextField t1, JTextField t2, JLabel resultLabel) {
        try {
            int a = Integer.parseInt(t1.getText());
            int b = Integer.parseInt(t2.getText());

            double result = 0;

            switch (operation) {
                case "add":
                    result = calculator.add(a, b);
                    break;
                case "subtract":
                    result = calculator.subtract(a, b);
                    break;
                case "multiply":
                    result = calculator.multiply(a, b);
                    break;
                case "divide":
                    result = calculator.divide(a, b);
                    break;
            }

            lastResult = result; // Save last result
            resultLabel.setText("Result: " + result);

        } catch (NumberFormatException nfe) {
            resultLabel.setText("Error: Please enter valid numbers!");
        } catch (ArithmeticException ae) {
            resultLabel.setText("Error: " + ae.getMessage());
        } catch (Exception e) {
            resultLabel.setText("Error: " + e.toString());
        }
    }
}
