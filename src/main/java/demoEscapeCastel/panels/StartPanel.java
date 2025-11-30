package demoEscapeCastel.panels;

import demoEscapeCastel.ascii.PrintAscii;

import javax.swing.*;
import java.awt.*;

public class StartPanel extends JPanel {

    private JButton startButton;
    private JTextArea asciiArea;

    public StartPanel() {
        setLayout(new BorderLayout());

        asciiArea = new JTextArea();
        asciiArea.setEditable(false);
        asciiArea.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 23));
        String logoAscii = PrintAscii.loadAsciiart("logo/logo1.txt");
        String castleAscii = PrintAscii.loadAsciiart("Castele.txt");

        asciiArea.setText(logoAscii + "\n\n");
        asciiArea.append(castleAscii);

        JScrollPane scroll = new JScrollPane(asciiArea);

        startButton = new JButton("Create player");

        JPanel buttonPanel = new JPanel();
        buttonPanel.add(startButton);

        add(scroll, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);
    }

    public JButton getStartButton() {
        return startButton;
    }
}
