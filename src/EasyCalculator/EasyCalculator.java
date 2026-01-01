package EasyCalculator;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.border.*;

public class EasyCalculator implements ActionListener {

    JLabel displayLabel, operatorLabel;
    JButton sevenButton, eightButton, nineButton;
    JButton fourButton, fiveButton, sixButton;
    JButton oneButton, twoButton, threeButton;
    JButton dotButton, zeroButton, equaltoButton;
    JButton divisionButton, multiplyButton, subButton, addButton;
    JButton clearButton;

    boolean isOperatorClicked = false;
    String oldValue = "";
    String operator = "";

    public EasyCalculator() {
        JFrame jf = new JFrame("Easy Calculator");
        jf.setSize(600, 600);
        jf.setLocation(300, 200);
        jf.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        jf.setLayout(null);

        
        JPanel panel = new JPanel() {
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g;
                GradientPaint gp = new GradientPaint(0, 0, Color.DARK_GRAY, 0, getHeight(), Color.BLACK);
                g2.setPaint(gp);
                g2.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        panel.setLayout(null);
        jf.setContentPane(panel);

        
        operatorLabel = new JLabel("");
        operatorLabel.setBounds(30, 10, 540, 20);
        operatorLabel.setForeground(Color.LIGHT_GRAY);
        operatorLabel.setHorizontalAlignment(SwingConstants.RIGHT);
        operatorLabel.setFont(new Font("Arial", Font.PLAIN, 16));
        panel.add(operatorLabel);

        // Main display
        displayLabel = new JLabel("0");
        displayLabel.setBounds(30, 40, 540, 60);
        displayLabel.setOpaque(true);
        displayLabel.setBackground(new Color(30, 30, 30));
        displayLabel.setForeground(Color.GREEN);
        displayLabel.setHorizontalAlignment(SwingConstants.RIGHT);
        displayLabel.setFont(new Font("Digital-7", Font.BOLD, 32));
        panel.add(displayLabel);

        // Create buttons
        createButton(panel);

        jf.setVisible(true);
    }

    private void createButton(JPanel panel) {
        Font btnFont = new Font("Arial", Font.BOLD, 18);

        
        sevenButton = createCalcButton("7", 30, 130, panel, btnFont);
        eightButton = createCalcButton("8", 130, 130, panel, btnFont);
        nineButton = createCalcButton("9", 230, 130, panel, btnFont);
        fourButton = createCalcButton("4", 30, 230, panel, btnFont);
        fiveButton = createCalcButton("5", 130, 230, panel, btnFont);
        sixButton = createCalcButton("6", 230, 230, panel, btnFont);
        oneButton = createCalcButton("1", 30, 330, panel, btnFont);
        twoButton = createCalcButton("2", 130, 330, panel, btnFont);
        threeButton = createCalcButton("3", 230, 330, panel, btnFont);
        zeroButton = createCalcButton("0", 130, 430, panel, btnFont);
        dotButton = createCalcButton(".", 30, 430, panel, btnFont);

        // Operator buttons
        divisionButton = createCalcButton("÷", 330, 130, panel, btnFont, new Color(255, 140, 0));
        multiplyButton = createCalcButton("×", 330, 230, panel, btnFont, new Color(255, 140, 0));
        subButton = createCalcButton("-", 330, 330, panel, btnFont, new Color(255, 140, 0));
        addButton = createCalcButton("+", 330, 430, panel, btnFont, new Color(255, 140, 0));

        equaltoButton = createCalcButton("=", 230, 430, panel, btnFont, new Color(0, 150, 0));
        clearButton = createCalcButton("Clear", 430, 430, panel, btnFont, Color.RED);
    }

    private JButton createCalcButton(String text, int x, int y, JPanel panel, Font font) {
        return createCalcButton(text, x, y, panel, font, new Color(60, 60, 60));
    }

    private JButton createCalcButton(String text, int x, int y, JPanel panel, Font font, Color bgColor) {
        JButton btn = new JButton(text);
        btn.setBounds(x, y, 80, 80);
        btn.setFont(font);
        btn.setBackground(bgColor);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setBorder(new RoundedBorder(15));

        // Hover effect
        btn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btn.setBackground(btn.getBackground().brighter());
            }

            public void mouseExited(java.awt.event.MouseEvent evt) {
                btn.setBackground(bgColor);
            }
        });

        btn.addActionListener(this);
        panel.add(btn);
        return btn;
    }

    public static void main(String[] args) {
        new EasyCalculator();
    }

    public void actionPerformed(ActionEvent e) {
        String currentText = displayLabel.getText();

        // Number buttons
        JButton source = (JButton) e.getSource();
        if (source == zeroButton || source == oneButton || source == twoButton || source == threeButton
                || source == fourButton || source == fiveButton || source == sixButton || source == sevenButton
                || source == eightButton || source == nineButton) {

            String num = source.getText();
            
            if (isOperatorClicked || currentText.equals("0")) {
                displayLabel.setText(num);
                isOperatorClicked = false;
            } 
            else {
                displayLabel.setText(currentText + num);
            }
        }

        // Dot button
        else if (source == dotButton) {
           
        	if (!currentText.contains(".")) {
                displayLabel.setText(currentText + ".");
            }
        }

        // Clear button
        else if (source == clearButton) {
            displayLabel.setText("0");
            operatorLabel.setText("");
            oldValue = "";
            operator = "";
            isOperatorClicked = false;
        }

        // Operator buttons
        else if (source == addButton || source == subButton || source == multiplyButton || source == divisionButton) {
            operator = source.getText();
            oldValue = displayLabel.getText();
            isOperatorClicked = true;
            operatorLabel.setText(oldValue + " " + operator);
        }

        // Equal button
        else if (source == equaltoButton) {
            float oldVal = Float.parseFloat(oldValue);
            float newVal = Float.parseFloat(displayLabel.getText());
            float result = 0;

            switch (operator) {
                case "+": result = oldVal + newVal; break;
                case "-": result = oldVal - newVal; break;
                case "×": result = oldVal * newVal; break;
                case "÷": result = oldVal / newVal; break;
            }

            displayLabel.setText(result + "");
            operatorLabel.setText(""); // Clear small operator label
            isOperatorClicked = true;
        }
    }

    // Rounded border class for modern buttons
    class RoundedBorder implements Border {
        private int radius;
        RoundedBorder(int radius) { this.radius = radius; }
        public Insets getBorderInsets(Component c) { return new Insets(this.radius+1, this.radius+1, this.radius+2, this.radius); }
        public boolean isBorderOpaque() { return true; }
        public void paintBorder(Component c, Graphics g, int x, int y, int width, int height) {
            g.setColor(Color.WHITE);
            g.drawRoundRect(x, y, width-1, height-1, radius, radius);
        }
    }
}
