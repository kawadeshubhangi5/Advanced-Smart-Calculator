package calsimanagment;

import javax.swing.*;
import java.awt.event.*;

public class Calculator1 {
        public static void main(String[] args) {

            JFrame f = new JFrame("Simple Calculator");

            JLabel l1 = new JLabel("Enter First Number:");
            l1.setBounds(30, 30, 150, 30);

            JTextField t1 = new JTextField();
            t1.setBounds(180, 30, 100, 30);

            JLabel l2 = new JLabel("Enter Second Number:");
            l2.setBounds(30, 70, 150, 30);

            JTextField t2 = new JTextField();
            t2.setBounds(180, 70, 100, 30);

            JButton b1 = new JButton("Add");
            b1.setBounds(30, 120, 80, 30);

            JButton b2 = new JButton("Subtract");
            b2.setBounds(120, 120, 100, 30);

            JButton b3 = new JButton("Multiply");
            b3.setBounds(30, 160, 100, 30);

            JButton b4 = new JButton("Divide");
            b4.setBounds(150, 160, 80, 30);

            JLabel result = new JLabel("Result: ");
            result.setBounds(30, 210, 250, 30);

            b1.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    int a = Integer.parseInt(t1.getText());
                    int b = Integer.parseInt(t2.getText());
                    result.setText("Result: " + (a + b));
                }
            });

            b2.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    int a = Integer.parseInt(t1.getText());
                    int b = Integer.parseInt(t2.getText());
                    result.setText("Result: " + (a - b));
                }
            });

            b3.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    int a = Integer.parseInt(t1.getText());
                    int b = Integer.parseInt(t2.getText());
                    result.setText("Result: " + (a * b));
                }
            });

            b4.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    int a = Integer.parseInt(t1.getText());
                    int b = Integer.parseInt(t2.getText());

                    if (b == 0) {
                        result.setText("Cannot divide by zero");
                    } else {
                        result.setText("Result: " + ((double) a / b));
                    }
                }
            });

            f.add(l1);
            f.add(t1);
            f.add(l2);
            f.add(t2);
            f.add(b1);
            f.add(b2);
            f.add(b3);
            f.add(b4);
            f.add(result);

            f.setSize(350, 300);
            f.setLayout(null);
            f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            f.setLocationRelativeTo(null);
            f.setVisible(true);
        }
    }

