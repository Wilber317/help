import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class HelpGUI extends JFrame implements ActionListener {

    // ============================================================
    // FIELDS
    // ============================================================
    private JTextArea helpDisplay;   // shows the help text
    private JButton quitBtn;         // quit button

    // ============================================================
    // CONSTRUCTOR: build the window
    // ============================================================
    public HelpGUI() {
        setTitle("Java Help");
        setSize(800, 800);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));
        setLocationRelativeTo(null);   // center on screen

        // ============================================================
        // TOP: TITLE LABEL
        // ============================================================
        JLabel title = new JLabel("Java Help System", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 20));
        title.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        add(title, BorderLayout.NORTH);

        // ============================================================
        // LEFT: MENU BUTTONS
        // ============================================================
        JPanel menuPanel = new JPanel();
        menuPanel.setLayout(new GridLayout(8, 1, 5, 5));
        menuPanel.setBorder(BorderFactory.createEmptyBorder(5, 10, 10, 5));

        String[] topics = {
            "1. if", "2. switch", "3. for",
            "4. while", "5. do-while", "6. break", "7. continue"
        };

        for (String topic : topics) {
            JButton btn = new JButton(topic);
            btn.setFont(new Font("Arial", Font.PLAIN, 14));
            btn.setFocusPainted(false);
            btn.setHorizontalAlignment(SwingConstants.LEFT);
            btn.addActionListener(this);
            menuPanel.add(btn);
        }

        add(menuPanel, BorderLayout.WEST);

        // ============================================================
        // CENTER: HELP DISPLAY
        // ============================================================
        helpDisplay = new JTextArea();
        helpDisplay.setEditable(false);
        helpDisplay.setFont(new Font("Monospaced", Font.PLAIN, 14));
        helpDisplay.setLineWrap(true);
        helpDisplay.setWrapStyleWord(true);
        helpDisplay.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        helpDisplay.setText("Welcome to Java Help!\n\nClick a topic on the left to see its syntax.");

        JScrollPane scrollPane = new JScrollPane(helpDisplay);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Help Content"));
        add(scrollPane, BorderLayout.CENTER);

        // ============================================================
        // BOTTOM: QUIT BUTTON
        // ============================================================
        quitBtn = new JButton("Quit");
        quitBtn.setFont(new Font("Arial", Font.BOLD, 14));
        quitBtn.setFocusPainted(false);
        quitBtn.addActionListener(e -> System.exit(0));

        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        bottomPanel.add(quitBtn);
        add(bottomPanel, BorderLayout.SOUTH);

        setVisible(true);
    }

    // ============================================================
    // EVENT HANDLING
    // ============================================================
    @Override
    public void actionPerformed(ActionEvent e) {
        String command = e.getActionCommand();

        // Match the button label to a topic and show its help
        switch (command) {
            case "1. if":
                helpDisplay.setText(
                    "The if:\n\n" +
                    "if(condition) statement;\n" +
                    "else statement;\n\n" +
                    "Example:\n" +
                    "if (x > 0)\n" +
                    "    System.out.println(\"Positive\");\n" +
                    "else\n" +
                    "    System.out.println(\"Not positive\");"
                );
                break;

            case "2. switch":
                helpDisplay.setText(
                    "The switch:\n\n" +
                    "switch(expression) {\n" +
                    "    case constant:\n" +
                    "        statement sequence\n" +
                    "        break;\n" +
                    "    // ...\n" +
                    "}\n\n" +
                    "Example:\n" +
                    "switch (day) {\n" +
                    "    case 1: System.out.println(\"Mon\"); break;\n" +
                    "    case 2: System.out.println(\"Tue\"); break;\n" +
                    "    default: System.out.println(\"Other\");\n" +
                    "}"
                );
                break;

            case "3. for":
                helpDisplay.setText(
                    "The for:\n\n" +
                    "for(init; condition; iteration)\n" +
                    "    statement;\n\n" +
                    "Example:\n" +
                    "for (int i = 0; i < 5; i++) {\n" +
                    "    System.out.println(i);\n" +
                    "}"
                );
                break;

            case "4. while":
                helpDisplay.setText(
                    "The while:\n\n" +
                    "while(condition)\n" +
                    "    statement;\n\n" +
                    "Example:\n" +
                    "int i = 0;\n" +
                    "while (i < 5) {\n" +
                    "    System.out.println(i);\n" +
                    "    i++;\n" +
                    "}"
                );
                break;

            case "5. do-while":
                helpDisplay.setText(
                    "The do-while:\n\n" +
                    "do {\n" +
                    "    statement;\n" +
                    "} while (condition);\n\n" +
                    "Note: The body runs at least once.\n\n" +
                    "Example:\n" +
                    "int i = 0;\n" +
                    "do {\n" +
                    "    System.out.println(i);\n" +
                    "    i++;\n" +
                    "} while (i < 5);"
                );
                break;

            case "6. break":
                helpDisplay.setText(
                    "The break:\n\n" +
                    "break;              // exits the loop/switch\n" +
                    "break label;        // exits the labeled block\n\n" +
                    "Example:\n" +
                    "for (int i = 0; i < 10; i++) {\n" +
                    "    if (i == 5) break;\n" +
                    "    System.out.println(i);\n" +
                    "}"
                );
                break;

            case "7. continue":
                helpDisplay.setText(
                    "The continue:\n\n" +
                    "continue;           // skips to next iteration\n" +
                    "continue label;     // skips to labeled loop's next iteration\n\n" +
                    "Example:\n" +
                    "for (int i = 0; i < 10; i++) {\n" +
                    "    if (i % 2 == 0) continue;\n" +
                    "    System.out.println(i);  // prints odd numbers only\n" +
                    "}"
                );
                break;
        }
    }

    // ============================================================
    // MAIN
    // ============================================================
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new HelpGUI());
    }
    
}
