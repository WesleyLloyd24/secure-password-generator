package com.wesleyarjunun.passwordgenerator;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.datatransfer.StringSelection;

public class PasswordGeneratorFrame extends JFrame {
    private final PasswordGenerator generator = new PasswordGenerator();
    private final JSpinner length = new JSpinner(new SpinnerNumberModel(16, 8, 64, 1));
    private final JCheckBox lower = new JCheckBox("Lowercase letters (a-z)", true);
    private final JCheckBox upper = new JCheckBox("Uppercase letters (A-Z)", true);
    private final JCheckBox numbers = new JCheckBox("Numbers (0-9)", true);
    private final JCheckBox symbols = new JCheckBox("Symbols (!@#$...)", true);
    private final JCheckBox excludeAmbiguous = new JCheckBox("Exclude ambiguous characters (I, l, 1, O, 0)", true);
    private final JTextField output = new JTextField();
    private final JLabel strength = new JLabel("Strength estimate: —");

    public PasswordGeneratorFrame() {
        setTitle("Secure Password Generator");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(560, 500);
        setMinimumSize(new Dimension(500, 460));
        setLocationRelativeTo(null);
        buildUI();
        generatePassword();
    }

    private void buildUI() {
        JPanel root = new JPanel(new BorderLayout(0, 18));
        root.setBorder(new EmptyBorder(24, 28, 24, 28));
        setContentPane(root);

        JLabel title = new JLabel("Secure Password Generator");
        title.setFont(title.getFont().deriveFont(Font.BOLD, 23f));
        JLabel subtitle = new JLabel("Create a random password locally on your device.");
        subtitle.setForeground(new Color(95, 105, 115));
        JPanel header = new JPanel();
        header.setLayout(new BoxLayout(header, BoxLayout.Y_AXIS));
        header.add(title);
        header.add(Box.createVerticalStrut(6));
        header.add(subtitle);
        root.add(header, BorderLayout.NORTH);

        JPanel body = new JPanel();
        body.setLayout(new BoxLayout(body, BoxLayout.Y_AXIS));
        JPanel lengthRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 8));
        lengthRow.add(new JLabel("Password length: "));
        length.setPreferredSize(new Dimension(75, 28));
        lengthRow.add(length);
        body.add(lengthRow);

        JPanel options = new JPanel();
        options.setLayout(new BoxLayout(options, BoxLayout.Y_AXIS));
        options.setBorder(BorderFactory.createTitledBorder("Character options"));
        options.add(lower); options.add(upper); options.add(numbers); options.add(symbols);
        options.add(Box.createVerticalStrut(5)); options.add(excludeAmbiguous);
        body.add(options);
        body.add(Box.createVerticalStrut(16));

        JPanel result = new JPanel(new BorderLayout(0, 8));
        result.setBorder(BorderFactory.createTitledBorder("Generated password"));
        output.setEditable(false);
        output.setHorizontalAlignment(JTextField.CENTER);
        output.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 17));
        output.setMargin(new Insets(10, 8, 10, 8));
        result.add(output, BorderLayout.CENTER);
        result.add(strength, BorderLayout.SOUTH);
        body.add(result);
        body.add(Box.createVerticalStrut(14));

        JButton generate = new JButton("Generate password");
        JButton copy = new JButton("Copy password");
        generate.addActionListener(e -> generatePassword());
        copy.addActionListener(e -> copyPassword());
        JPanel buttons = new JPanel(new GridLayout(1, 2, 10, 0));
        buttons.add(generate); buttons.add(copy);
        body.add(buttons);

        JLabel note = new JLabel("Generated locally. Passwords are not saved or sent anywhere.");
        note.setForeground(new Color(95, 105, 115));
        note.setFont(note.getFont().deriveFont(11f));
        body.add(Box.createVerticalStrut(12));
        body.add(note);
        root.add(body, BorderLayout.CENTER);
    }

    private void generatePassword() {
        try {
            String password = generator.generate((Integer) length.getValue(), lower.isSelected(),
                    upper.isSelected(), numbers.isSelected(), symbols.isSelected(), excludeAmbiguous.isSelected());
            output.setText(password);
            int groups = (lower.isSelected() ? 1 : 0) + (upper.isSelected() ? 1 : 0)
                    + (numbers.isSelected() ? 1 : 0) + (symbols.isSelected() ? 1 : 0);
            int size = password.length();
            if (size >= 20 && groups >= 3) strength.setText("Strength estimate: Very strong");
            else if (size >= 14 && groups >= 3) strength.setText("Strength estimate: Strong");
            else if (size >= 12 && groups >= 2) strength.setText("Strength estimate: Moderate");
            else strength.setText("Strength estimate: Basic — consider more length and character types.");
        } catch (IllegalArgumentException ex) {
            output.setText("");
            strength.setText(ex.getMessage());
        }
    }

    private void copyPassword() {
        if (output.getText().isBlank()) return;
        Toolkit.getDefaultToolkit().getSystemClipboard()
                .setContents(new StringSelection(output.getText()), null);
        JOptionPane.showMessageDialog(this, "Password copied to clipboard.",
                "Copied", JOptionPane.INFORMATION_MESSAGE);
    }
}
